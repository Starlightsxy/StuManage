package com.sxy.studentmanage.controller;


import com.sxy.studentmanage.constant.ValidMessage;
import com.sxy.studentmanage.service.GradeService;
import com.sxy.studentmanage.utils.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ValidMessage.GRADE_REQUEST_MAPPING)
@RequiredArgsConstructor
public class GradeController {
    private final GradeService gradeService;


    /**
     * 展示下拉框的数据
     *
     * @return
     */
    @GetMapping("grades/sel")
    public Result getGradeSelList() {
        return Result.success(gradeService.getGradeSelList());
    }

    /**
     * 获取所有grade数据
     *
     * @return
     */
    @GetMapping("grades")
    public Result getGrades() {

        return Result.success(gradeService.getGrades());
    }
/*
    @DeleteMapping("del/{id}")
    public Result DelGrade(@PathVariable Integer id) {
        return Result.success(gradeService.delGradeById(id));
    }*/
}
