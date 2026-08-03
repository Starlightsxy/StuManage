package com.sxy.studentmanage.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.util.CollectionUtils;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
public class BeanMapUtils {
    /**
     * 将指定 Bean 对象转换成 Map
     *
     * @param bean 指定 bean 对象
     * @return 返回一个 Map
     */
    public static Map<String, String> beanToStringMap(Object bean) {
        if (bean == null) {
            return new HashMap<>();
        }
        Map<String, String> map = new HashMap<>();
        BeanMap beanMap = BeanMap.create(bean);

        for (Object key : beanMap.keySet()) {
            Object value = beanMap.get(key);
            // 只 put 非 null 的值
            if (value != null) {
                map.put(key.toString(), value.toString());
            }
        }
        return map;
    }


    /**
     * 将 Map 转换为指定类型的 Bean 对象
     *
     * @param map   源数据 Map，key 为字段名，value 为字段值
     * @param clazz 目标 Bean 的 Class 类型
     * @param <T>   泛型类型
     * @return 转换后的 Bean 对象
     * @throws RuntimeException 如果转换失败（如实例化异常、类型不匹配等）
     */
    // TODO 这里由于读取元素时都是读取的String但也有些Integer这里没有做自动类型转换，所以这里先不用这个方法
    public static <T> T mapToBean(Map<Object, Object> map, Class<T> clazz) {
        if (CollectionUtils.isEmpty(map)) {
            log.error("map is empty");
            return null;
        }
        try {
            T t = clazz.getConstructor().newInstance();
            BeanMap beanMap = BeanMap.create(t);
            // 增加类型转换，避免类型不匹配
            map.forEach((k, v) -> {
                if (k != null) {

                    beanMap.put(k.toString(), v);
                }
            });
            return t;
        } catch (Exception e) {
            throw new RuntimeException("对象转换失败: " + e.getMessage(), e);
        }
    }

    public static Map<byte[], byte[]> beanToMapBytes(Object bean) {
        if (bean == null) {
            return new HashMap<>();
        }
        Map<byte[], byte[]> map = new HashMap<>();
        BeanMap beanMap = BeanMap.create(bean);
        for (Object key : beanMap.keySet()) {
            Object value = beanMap.get(key);
            if (value != null) {
                map.put(key.toString().getBytes(StandardCharsets.UTF_8), value.toString().getBytes(StandardCharsets.UTF_8));
            }
        }
        return map;
    }

    /**
     * 进一步封装BeanUtils的copyProperties方法，
     * 使得能够对list集合的数据批量属性赋值
     *
     * @param sourceList  源列表
     * @param targetClass 目标类型的 Class 对象
     * @param <S>         源类型
     * @param <T>         目标类型
     * @return 转换后的列表
     */
    public static <S, T> List<T> copyPropertiesList(List<S> sourceList, Class<T> targetClass) {
        if (CollectionUtils.isEmpty(sourceList)) {
            throw new NullPointerException();
        }
        return sourceList.stream().map((s) -> {
            try {
                // 3. 创建目标类实例
                T target = targetClass.getDeclaredConstructor().newInstance();
                // 4. 复制属性
                BeanUtils.copyProperties(s, target);
                return target;
            } catch (Exception e) {
                throw new RuntimeException("对象转换失败: " + e.getMessage(), e);
            }

        }).collect(Collectors.toList());

    }

}
