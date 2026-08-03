package com.sxy.studentmanage.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.mapper.GradeMapper;
import com.sxy.studentmanage.pojo.Grade;
import com.sxy.studentmanage.service.GradeService;
import com.sxy.studentmanage.utils.BeanMapUtils;
import com.sxy.studentmanage.vo.gradevo.GradeSelVO;
import com.sxy.studentmanage.vo.gradevo.GradeVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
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
public class GradeServiceImpl extends ServiceImpl<GradeMapper, Grade> implements GradeService {
    private final GradeMapper gradeMapper;
    private final RedisTemplate<String, Object> jsonRedisTemplate;
    private final String strKey = SystemConstEnum.GRADE_REDIS_KEY.getStringValue();
    private final String zsetKey = SystemConstEnum.GRADE_REDIS_ZSET_KEY.getStringValue();
    private final Integer expire = Integer.parseInt(SystemConstEnum.GRADE_REDIS_CACHE_EXPIRE.getStringValue());

    /**
     * 展示下拉框数据
     *
     * @return
     */
    @Override
    public List<GradeSelVO> getGradeSelList() {
        return this.list().stream().map((item) -> {
            var gradeSelVO = new GradeSelVO();
            BeanUtils.copyProperties(item, gradeSelVO);
            return gradeSelVO;
        }).collect(Collectors.toList());
    }

    @Override
    public List<GradeVO> getGrades() {
        // 查询redis

        // 通过 zset 获取教师编号
        Long total = jsonRedisTemplate.opsForZSet().zCard(zsetKey);
        // 不存在表示没有数据，就需要查询数据库并写入缓存
        if (total == null || total == 0) {
            // 获取mysql数据
            List<Grade> gradeList = this.list();
            if (gradeList == null || gradeList.isEmpty()) {
                return new ArrayList<>();
            }
            // 属性拷贝
            List<GradeVO> gradeVOS = BeanMapUtils.copyPropertiesList(gradeList, GradeVO.class);

            // 缓存到 redis 中
            cache(gradeVOS);
            return gradeVOS;
        }
        // 查询缓存
        Set<String> gradeNos = Objects.requireNonNull(jsonRedisTemplate.opsForZSet()
                        .range(zsetKey, 0, -1))
                .stream()
                .map(Object::toString)
                .collect(Collectors.toSet());
        if (gradeNos.isEmpty()) {
            return new ArrayList<>();
        }
        List<GradeVO> result = new ArrayList<>();
        for (String no : gradeNos) {
            String key = strKey + no;
            GradeVO grv = (GradeVO) jsonRedisTemplate.opsForValue().get(key);
            result.add(grv);
        }
        return result;
    }


    /**
     * 缓存在 redis 中的数据
     *
     * @param grades 缓存的数据
     */
    private void cache(List<GradeVO> grades) {
        if (grades == null || grades.isEmpty()) {
            return;
        }
        // 存入redis
        grades.forEach(g -> {
            // 存hash 并设置过期时间
            jsonRedisTemplate.opsForValue().set(strKey + g.getGradeNo(), g, expire, TimeUnit.MINUTES);
            jsonRedisTemplate.expire(strKey + g.getGradeNo(), expire, TimeUnit.SECONDS);

            // 存zset
            jsonRedisTemplate.opsForZSet().add(zsetKey, String.valueOf(g.getGradeNo()), g.getGradeNo().doubleValue());
        });
        // 设置zset的过期时间
        jsonRedisTemplate.expire(zsetKey, expire, TimeUnit.SECONDS);
        log.info("缓存了 {} 条年级数据", grades.size());
    }
/*
    *//**
     * 根据年级id删除年级
     *
     * @param id
     *//*
    @Override
    public void delGradeById(Integer id) {
        // 判断这个年级下面有没有班级，班级中有没有学生，如果都没有则就可以删除

        this.removeById(id);
    }*/
}
