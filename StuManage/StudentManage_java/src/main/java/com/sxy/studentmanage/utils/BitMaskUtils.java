package com.sxy.studentmanage.utils;

import com.sxy.studentmanage.constant.SubjectEnum;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 位掩码存储判断，
 *
 * @author 洁心未眠
 * @Package com.sxy.utils
 * @date 2026/7/21 22:36
 */
public class BitMaskUtils {

    /**
     * 该方法用于获取数字的位值
     *
     * @param code 传入的目标数
     * @return 返回位
     */
    public static int getBit(int code) {

        return 1 << (code - 1);
    }

    /**
     * 该方法用于将多个数据进行合并成一个数据
     *
     * @param nums 数据集合
     * @return 返回位掩码
     */
    public static int store(int... nums) {
        int mask = 0;
        for (int num : nums) {
            mask |= getBit(num);
        }
        return mask;
    }

    /**
     * 该方法用于检查位掩码是否包含某个数字
     *
     * @param mask 位掩码
     * @param num  某个数字
     * @return 返回boolean
     */
    public static boolean has(int mask, int num) {
        return (mask & getBit(num)) != 0;
    }

    /**
     * 根据掩码位获取所有科目代码
     *
     * @param mask
     * @return
     */
    public static List<Integer> getCodesByMask(Integer mask) {
        if (mask == null || mask == 0) {
            return Collections.emptyList();
        }
//        这是 Java 8 引入的 IntStream 流 API，用于生成一个包含起始和结束值的整数范围流
        return IntStream.rangeClosed(1, 9)
                .filter(i -> has(mask, i))
                .boxed() //将基本类型 int 包装成引用类型 Integer。
                .collect(Collectors.toList());
    }

    /**
     * 根据掩码位获取所有科目列表
     *
     * @param mask 位掩码
     */
    public static List<String> getSubjectsByMask(Integer mask) {
        if (mask == null || mask == 0) {
            return Collections.emptyList();
        }
        List<String> subjects = new ArrayList<>();

        for (int i = 1; i <= 9; i++) {
            if (has(mask, i)) {
                subjects.add(SubjectEnum.getNameByCode(i).getName());
            }
        }
        return subjects;
    }
}
