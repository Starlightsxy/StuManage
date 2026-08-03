package com.sxy.studentmanage.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.mapper.TeacherMapper;
import com.sxy.studentmanage.pojo.Teacher;
import com.sxy.studentmanage.service.TeacherService;
import com.sxy.studentmanage.utils.BeanMapUtils;
import com.sxy.studentmanage.utils.BitMaskUtils;
import com.sxy.studentmanage.vo.teachervo.TeacherVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Slf4j
public class TeacherServiceImpl extends ServiceImpl<TeacherMapper, Teacher> implements TeacherService {
    private final TeacherMapper teacherMapper;
    private final RedisTemplate<String, Object> jsonRedisTemplate;
    private final String strKey = SystemConstEnum.TEACHER_REDIS_KEY.getStringValue();
    private final String zsetKey = SystemConstEnum.TEACHER_REDIS_ZSET_KEY.getStringValue();
    private final Integer expire = Integer.parseInt(SystemConstEnum.TEACHER_REDIS_CACHE_EXPIRE.getStringValue());

    /**
     * 获取教师数据，并将其中的role位掩码转换成对应的数据
     *
     * @return
     */
    @Override
    public List<TeacherVO> getTeachers() {
        // 查询redis

        // 通过 zset 获取教师编号
        Long total = jsonRedisTemplate.opsForZSet().zCard(zsetKey);
        // 不存在表示没有数据，就需要查询数据库并写入缓存
        if (total == null || total == 0) {
            // 获取mysql数据
            List<Teacher> teacherList = this.list();
            if (teacherList == null || teacherList.isEmpty()) {
                return new ArrayList<>();
            }
            // 属性拷贝
            List<TeacherVO> teacherVOS = BeanMapUtils.copyPropertiesList(teacherList, TeacherVO.class);
            // 处理位掩码
            teacherVOS.forEach(teacher -> {
                // 根据掩码位获取所有代码列表
                List<Integer> codesByMask = BitMaskUtils.getCodesByMask(teacher.getSubject());
                teacher.setSubjectCode(codesByMask);

                // 根据掩码位获取所有科目列表
                List<String> subjectsByMask = BitMaskUtils.getSubjectsByMask(teacher.getSubject());
                teacher.setSubjectName(subjectsByMask);
            });
            // 缓存到 redis 中
            cache(teacherVOS);
            return teacherVOS;
        }
        // 查询缓存
        Set<String> teacherNos = Objects.requireNonNull(jsonRedisTemplate.opsForZSet()
                        .range(zsetKey, 0, -1))
                .stream()
                .map(Object::toString)
                .collect(Collectors.toSet());
        if (teacherNos.isEmpty()) {
            return new ArrayList<>();
        }
        List<TeacherVO> result = new ArrayList<>();
        for (String no : teacherNos) {
            String key = strKey + no;
            TeacherVO tvo = (TeacherVO) jsonRedisTemplate.opsForValue().get(key);
            result.add(tvo);
        }
        return result;
    }


    /**
     * 缓存在 redis 中的数据
     *
     * @param teachers 缓存的数据
     */
    private void cache(List<TeacherVO> teachers) {
        if (teachers == null || teachers.isEmpty()) {
            return;
        }
        // 存入redis
        teachers.forEach(t -> {
            // 存hash 并设置过期时间
            jsonRedisTemplate.opsForValue().set(strKey + t.getTeacherNo(), t, expire, TimeUnit.MINUTES);
            jsonRedisTemplate.expire(strKey + t.getTeacherNo(), expire, TimeUnit.SECONDS);

            // 存zset
            jsonRedisTemplate.opsForZSet().add(zsetKey, String.valueOf(t.getTeacherNo()), t.getTeacherNo().doubleValue());
        });
        // 设置zset的过期时间
        jsonRedisTemplate.expire(zsetKey, expire, TimeUnit.SECONDS);
        log.info("缓存了 {} 条教师数据", teachers.size());
    }
}
