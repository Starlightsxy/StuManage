package com.sxy.studentmanage.Exception;

// 自定义业务异常
public class BusinessException extends RuntimeException{

    public BusinessException(String message){
        super(message);
    }
    public BusinessException(String message, Throwable cause) {
        super(message, cause);  // 支持传入原始异常
    }
}
