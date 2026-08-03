package com.sxy.studentmanage.constant;

import lombok.Getter;

import java.util.Arrays;

/**
 * 定义枚举类位掩码学科
 *
 * @author 洁心未眠
 * @Package com.sxy.api.constant
 * @date 2026/7/21 23:17
 */
@Getter
public enum SubjectEnum {
    CHINESE(1, "语文"),
    MATH(2, "数学"),
    ENGLISH(3, "英语"),
    BIOLOGY(4, "生物"),
    CHEMISTRY(5, "化学"),
    GEOGRAPHY(6, "地理"),
    PHYSICAL(7, "体育"),
    HISTORY(8, "历史"),
    POLITICS(9, "政治");
    private final Integer code;
    private final String name;

    SubjectEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    /**
     * 根据code查找对应的名称
     * @param code code
     * @return
     */
    public static SubjectEnum getNameByCode(Integer code) {
        return Arrays.stream(SubjectEnum.values())
                .filter(e -> e.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }
}
