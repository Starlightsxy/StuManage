package com.sxy.studentmanage.controller;


import com.sxy.studentmanage.constant.ValidMessage;
import com.sxy.studentmanage.service.TeacherService;
import com.sxy.studentmanage.utils.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ValidMessage.TEACHER_REQUEST_MAPPING)
@RequiredArgsConstructor
public class TeaController {
    private final TeacherService teacherService;

    @GetMapping("/teachers")
    public Result teachers() {
        return Result.success(teacherService.getTeachers());
    }
}
