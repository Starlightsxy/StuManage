package com.sxy.studentmanage.controller;

import com.sxy.studentmanage.constant.ValidMessage;
import com.sxy.studentmanage.service.ClassesService;
import com.sxy.studentmanage.utils.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ValidMessage.CLASS_REQUEST_MAPPING)
@RequiredArgsConstructor
public class ClassController {
    private final ClassesService classesService;

    /**
     * 展示下拉框的数据
     *
     * @return
     */
    @GetMapping("/Sel/list")
    public Result getClassSelList() {
        return Result.success(classesService.getSelList());
    }

    @GetMapping("/classes")
    public Result getClasses() {
        return Result.success(classesService.getClasses());
    }
}
