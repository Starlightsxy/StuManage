package com.sxy.studentmanage.utils;

public class BaseContext {
    //  设置一个ThreadLocal对象，用于存储当前线程的用户id
    public static ThreadLocal<Long> threadLocal = new ThreadLocal<>();

    //  设置一个方法，用于存储当前线程的用户id
    public static void setCurrentId(Long id) {
        threadLocal.set(id);
    }

    //  设置一个方法，用于获取当前线程的用户id
    public static Long getCurrentId() {
        return threadLocal.get();
    }

    //  设置一个方法，用于移除当前线程的用户id
    public static void removeCurrentId() {
            threadLocal.remove();
    }
}