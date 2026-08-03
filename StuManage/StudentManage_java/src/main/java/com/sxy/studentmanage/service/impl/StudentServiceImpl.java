package com.sxy.studentmanage.service.impl;

import cn.hutool.poi.excel.ExcelUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sxy.studentmanage.Exception.BusinessException;
import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.dto.student.StuDataSaveDTO;
import com.sxy.studentmanage.dto.student.StuExportDTO;
import com.sxy.studentmanage.pojo.Student;
import com.sxy.studentmanage.utils.BeanMapUtils;
import com.sxy.studentmanage.vo.pagevo.PageVO;
import com.sxy.studentmanage.vo.studentvo.StuListVO;
import com.sxy.studentmanage.mapper.StudentMapper;
import com.sxy.studentmanage.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service

public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {
    private final StudentMapper studentMapper;
    private final RedisTemplate<String,String> stringRedisTemplate;
    private final String hashKey = SystemConstEnum.STUS_REDIS_HASH_KEY.getStringValue();
    private final String zsetKey = SystemConstEnum.STUS_REDIS_ZSET_KEY.getStringValue();

    @Transactional
    @Override
    public PageVO<StuListVO> getStudentPage(int currentPage, int pageSize) {

        var zsetOps = stringRedisTemplate.opsForZSet();
        var total = zsetOps.zCard(SystemConstEnum.STUS_REDIS_ZSET_KEY.getStringValue());
        if (total == null || total == 0) {
            var startWriteTime = Instant.now().toEpochMilli();
            var allStudent = studentMapper.selectAllStudentsWithInfo();
            total = (long) allStudent.size();

//            通过管道机制将所有写入数据封装成一个请求，避免每个写入都是一次网络请求，百万数据下网络开销巨大。这里只需要几百毫秒
            stringRedisTemplate.executePipelined((RedisCallback<Object>) conn -> {
                for (StuListVO stuListVO : allStudent) {
                    // 存储hash数据
                    conn.hashCommands().hMSet(
                            (hashKey + stuListVO.getStuNo()).getBytes(StandardCharsets.UTF_8),
                            BeanMapUtils.beanToMapBytes(stuListVO)
                    );
                    // 设置hash的过期时间
                    conn.keyCommands().expire((hashKey + stuListVO.getStuNo()).getBytes(StandardCharsets.UTF_8), 60);

                    // 存储zset数据
                    conn.zSetCommands().zAdd(
                            zsetKey.getBytes(StandardCharsets.UTF_8),
                            stuListVO.getStuNo(),
                            stuListVO.getStuNo().toString().getBytes(StandardCharsets.UTF_8)
                    );
                }
                // 为整个zset key 设置过期时间
                conn.keyCommands().expire(zsetKey.getBytes(StandardCharsets.UTF_8), 60);
                return null;
            });


            var endWriteTime = Instant.now().toEpochMilli();
            System.out.println("写入耗时时间：" + (endWriteTime - startWriteTime));

        }
        var start = (currentPage - 1) * pageSize;
        var end = start + pageSize - 1;
        Set<String> ids = zsetOps.range(zsetKey, start, end);
        var result = new ArrayList<StuListVO>();
        if (ids == null) {
            throw new BusinessException(SystemConstEnum.DATA_LOAD_ERROR.getStringValue());
        }


        // Pipeline 批量查 Hash
        var startReadTime = Instant.now().toEpochMilli();

        //            通过管道机制将所有查询放入一个请求，避免每个查询都是一次网络请求，百万数据下网络开销巨大，这里只需要几百毫秒
        var pipeLinedResults = stringRedisTemplate.executePipelined((RedisCallback<Object>) connection -> {
            for (Object id : ids) {
                connection.hashCommands().hGetAll((hashKey + id).getBytes(StandardCharsets.UTF_8));
            }
            return null;
        });
        for (Object obj : pipeLinedResults) {
            var fields = (Map<String, Object>) obj;
            if (fields == null || fields.isEmpty()) continue;
            var StuListVO = new StuListVO();
            StuListVO.setStuNo(Integer.parseInt(fields.get("stuNo").toString()));
            StuListVO.setStuName(fields.get("stuName").toString());
            StuListVO.setStuSex(Integer.parseInt(fields.get("stuSex").toString()));
            StuListVO.setStuAge(Integer.parseInt(fields.get("stuAge").toString()));
            StuListVO.setGradeName(fields.get("gradeName").toString());
            StuListVO.setClassName(fields.get("className").toString());

            result.add(StuListVO);
        }


        var stuPageVO = new PageVO<StuListVO>();
        stuPageVO.setTotal(total);
        stuPageVO.setPageList(result);


        var endReadTime = Instant.now().toEpochMilli();
        System.out.println("读取耗时时间：" + (endReadTime - startReadTime));


        return stuPageVO;
    }


    @Override
    public void exportStudentToExcel(List<StuExportDTO> stuExportDTOList, HttpServletResponse response) {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        var fileName = URLEncoder.encode("学生信息", StandardCharsets.UTF_8).replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

        var writer = ExcelUtil.getWriter(true);
        writer.addHeaderAlias("stuNo", "编号");
        writer.addHeaderAlias("stuName", "姓名");
        writer.addHeaderAlias("stuSex", "性别");
        writer.addHeaderAlias("stuAge", "年龄");
        writer.addHeaderAlias("stuGrade", "年级");
        writer.addHeaderAlias("stuClass", "班级");
        writer.write(stuExportDTOList, true);

        try {
            writer.flush(response.getOutputStream(), true);
        } catch (IOException e) {
            throw new BusinessException(SystemConstEnum.DOWNLOAD_ERROR.getStringValue());
        }
        writer.close();
    }

    @Override
    public boolean delStuByStuNo(List<Integer> stuNos) {
        // 用 LambdaQueryWrapper 批量删除 MySQL，绕过 3.5.14 的 deleteByIds bug
        this.remove(new LambdaQueryWrapper<Student>().in(Student::getStuNo, stuNos));
        // 删除 Redis Hash
        var hashKeys = stuNos.stream().map(id -> hashKey + id).collect(Collectors.toList());
        stringRedisTemplate.delete(hashKeys);
        // 从 Sorted set 批量移除
        // ✅ 逐个删除 ZSet 中的元素
        for (Integer stuNo : stuNos) {
            stringRedisTemplate.opsForZSet().remove(zsetKey, String.valueOf(stuNo));
        }

        return true;
    }

    // 同时操作redis和Mysql 添加事物谨防脏数据
    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean saveOrUpd(StuDataSaveDTO stuDataSaveDTO) {
        var student = new Student();
        BeanUtils.copyProperties(stuDataSaveDTO, student);


        try {
            /*this.saveOrUpdate(student);

            // 不为空则修改，直接改redisHash数据
            if (stuDataSaveDTO.getStuNo() != null) {
                // key有可能过期了，那就不修改redis中的数据
                if (!stringRedisTemplate.hasKey(hashKey + stuDataSaveDTO.getStuNo())) {
                    return true;
                }
                // 通过反射获取对象的所有属性字段进行循环修Hash的值
                var declaredField = stuDataSaveDTO.getClass().getDeclaredFields();
                for (Field field : declaredField) {
                    field.setAccessible(true);
                    stringRedisTemplate.opsForHash().put(
                            hashKey + stuDataSaveDTO.getStuNo(),
                            field.getName(),
                            String.valueOf(field.get(stuDataSaveDTO))
                    );
                }
                return true;

            }
            // 如果是新增的话则就要修改redisZset列表中的值，并新加一条hash值
            // 通过beanMap  实体类字段转换Map直接存入
            stringRedisTemplate.opsForHash().putAll(hashKey + student.getStuNo(), BeanMapUtils.beanToStringMap(student));
            stringRedisTemplate.opsForZSet().add(zsetKey, student.getStuNo().toString(), student.getStuNo().longValue());
*/

            //TODO 先更新数据库，在删除缓存，redis数据一致性问题的旁路模式
            this.saveOrUpdate(student);
            stringRedisTemplate.delete(hashKey);
            stringRedisTemplate.delete(zsetKey);


        } catch (Exception e) {
            e.printStackTrace();
            throw new BusinessException("MySql异常：" + e.getMessage(), e);
        }


        return true;
    }
}