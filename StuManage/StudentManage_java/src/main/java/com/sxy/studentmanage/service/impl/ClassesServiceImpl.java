package com.sxy.studentmanage.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.mapper.ClassesMapper;
import com.sxy.studentmanage.pojo.Classes;
import com.sxy.studentmanage.service.ClassesService;
import com.sxy.studentmanage.utils.BeanMapUtils;
import com.sxy.studentmanage.vo.classvo.ClassSelVO;
import com.sxy.studentmanage.vo.classvo.ClassesVO;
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
public class ClassesServiceImpl extends ServiceImpl<ClassesMapper, Classes> implements ClassesService {
    private final ClassesMapper classesMapper;
    private final RedisTemplate<String, Object> jsonRedisTemplate;
    private final String hashKey = SystemConstEnum.CLASS_REDIS_HASH_KEY.getStringValue();
    private final String zsetKey = SystemConstEnum.CLASS_REDIS_ZSET_KEY.getStringValue();

    /**
     * 获取班级的下拉选择框
     *
     * @return 返回集合类型
     */
    @Override
    public List<ClassSelVO> getSelList() {
        return BeanMapUtils.copyPropertiesList(this.list(), ClassSelVO.class);
    }

    /**
     * 获取所有班级信息
     *
     * @return
     */
    @Override
    public List<ClassesVO> getClasses() {
        // 查询redis缓存

        // 通过zset获取班级编号
        Long total = jsonRedisTemplate.opsForZSet().zCard(zsetKey);
        // 不存在查询数据库并写入缓存
        if (total == null || total == 0) {
            // 查询mysql
            List<ClassesVO> classes = classesMapper.getClasses();
            if (classes == null || classes.isEmpty()) {
                return new ArrayList<>();
            }
            // 缓存到redis中
            cache(classes);
            return classes;
        }

        // 存在从redis缓存中获取数据
        // 从0开始到总数据 - 1获取所有数据
        Set<String> classNos = Objects.requireNonNull(jsonRedisTemplate.opsForZSet()
                        .range(zsetKey, 0, total - 1))
                .stream()
                .map(Object::toString)
                .collect(Collectors.toSet());
        // 如果zset为空返回空集合
        if (classNos.isEmpty()) {
            return new ArrayList<>();
        }
        // 遍历编号，从hash获取每个班级
        List<ClassesVO> result = new ArrayList<>();
        for (String no : classNos) {
            String key = hashKey + no;
            ClassesVO cls = (ClassesVO) jsonRedisTemplate.opsForValue().get(key);
            result.add(cls);

        }
        System.out.println(result);
        return result;

    }

    /**
     * 缓存在 redis 中的数据
     *
     * @param classes 缓存的数据
     */
    private void cache(List<ClassesVO> classes) {
        if (classes == null || classes.isEmpty()) {
            return;
        }
        // 存入redis
        classes.forEach(c -> {
            // 存hash 并设置过期时间
            jsonRedisTemplate.opsForValue().set(hashKey + c.getClassesNo(), c, 360, TimeUnit.MINUTES);
            jsonRedisTemplate.expire(hashKey + c.getClassesNo(), 360, TimeUnit.SECONDS);

            // 存zset
            jsonRedisTemplate.opsForZSet().add(zsetKey, String.valueOf(c.getClassesNo()), c.getClassesNo().doubleValue());
        });
        // 设置zset的过期时间
        jsonRedisTemplate.expire(zsetKey, 360, TimeUnit.SECONDS);
        log.info("缓存了 {} 条班级数据", classes.size());
    }
}
