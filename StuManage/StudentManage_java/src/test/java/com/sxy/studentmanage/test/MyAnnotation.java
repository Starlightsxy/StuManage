package com.sxy.studentmanage.test;


import java.util.ArrayList;
import java.util.List;

public final class MyAnnotation {
    private final List<String> list;


    public MyAnnotation(List<String> list) {
        // 创建拷贝对象赋值，防止外部修改影响到内部状态 而破坏不可变性
        this.list = new ArrayList<>(list);
    }

    public List<String> getList() {
        // 创建拷贝对象赋值返回，保护内部对象，防止因调用.add方法修改内容  而破坏不可变性
        return new ArrayList<>(list);
    }

}
