package com.sxy.studentmanage.utils;

import org.springframework.cglib.beans.BeanMap;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class beanMap {
    public static Map<String,Object> beanToMap(Object bean) {
        Map<String, Object> map = new HashMap<>();
        BeanMap beanMap = BeanMap.create(bean);
        for (Object key : beanMap.keySet()) {
            map.put(key.toString(), beanMap.get(key));
        }
        return map;
    }

    public static Map<byte[],byte[]> beanToMapBytes(Object bean) {
        Map<byte[],byte[]> map = new HashMap<>();
        BeanMap beanMap = BeanMap.create(bean);
        for (Object key : beanMap.keySet()) {
            map.put(key.toString().getBytes(StandardCharsets.UTF_8), beanMap.get(key).toString().getBytes(StandardCharsets.UTF_8));
        }
        return map;
    }
}
