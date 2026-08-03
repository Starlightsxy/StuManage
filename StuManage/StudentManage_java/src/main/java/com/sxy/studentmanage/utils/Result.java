package com.sxy.studentmanage.utils;

import com.sxy.studentmanage.constant.SystemConstEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {

    private int code;
    private String msg;
    private Object data;

    public static Result success(String msg) {
        return new Result(Integer.parseInt(SystemConstEnum.SUCCESS.getStringValue()), msg, null);
    }

    public static Result success(Object data) {
        return new Result(Integer.parseInt(SystemConstEnum.SUCCESS.getStringValue()), null, data);
    }

    public static Result success(Object data, String msg) {
        return new Result(Integer.parseInt(SystemConstEnum.SUCCESS.getStringValue()), msg, data);
    }

    public static Result error(String msg) {
        return new Result(Integer.parseInt(SystemConstEnum.ERROR.getStringValue()), msg, null);
    }

}
