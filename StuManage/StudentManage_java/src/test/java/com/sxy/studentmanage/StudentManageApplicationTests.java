package com.sxy.studentmanage;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;
import java.util.List;

@SpringBootTest
public class StudentManageApplicationTests {

    @Autowired
    private StudentService studentService;

    @Test
    public void TEST() {

        var startTime = Instant.now().toEpochMilli();

        List<Student> list = studentService.list();
        var endTime = Instant.now().toEpochMilli();
        System.out.println("耗时：" + (endTime - startTime) + "数据量：" + list.size());
    }
}