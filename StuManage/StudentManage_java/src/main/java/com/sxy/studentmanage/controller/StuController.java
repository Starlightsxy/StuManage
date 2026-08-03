package com.sxy.studentmanage.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.constant.ValidMessage;
import com.sxy.studentmanage.dto.student.StuDataSaveDTO;
import com.sxy.studentmanage.dto.student.StuExportRequest;
import com.sxy.studentmanage.pojo.Student;
import com.sxy.studentmanage.service.StudentService;
import com.sxy.studentmanage.utils.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(ValidMessage.STU_REQUEST_MAPPING)
@Validated

public class StuController {

    private final StudentService studentService;

    @GetMapping("/PageStu/{currentPage}/{pageSize}")
    public Result PageStu(@Min(value = 1, message = "当前页码不能小于1")
                              @PathVariable int currentPage,
                          @Min(value = 1, message = "每页条数不能小于1")
                          @PathVariable int pageSize) {
        return Result.success(studentService.getStudentPage(currentPage, pageSize), null);
    }

    @PostMapping("/export")
    public void exportStuData(@Valid @RequestBody StuExportRequest stuExportRequest, HttpServletResponse response) {
        studentService.exportStudentToExcel(stuExportRequest.getStuExportDTOList(), response);
    }

    @DeleteMapping("/delStu")
    public Result delStuData(@RequestParam("stuNos") @NotEmpty(message = "学号列表不能为空") List<Integer> stuNos) {
          studentService.delStuByStuNo(stuNos);
        return Result.success(SystemConstEnum.DELETE_SUCCEEDED.getStringValue());
    }


    @PostMapping("/saveStu")
    public Result saveStuData(@RequestBody @Valid StuDataSaveDTO stuDataSaveDTO) throws IllegalAccessException {
        studentService.saveOrUpd(stuDataSaveDTO);
        return Result.success(SystemConstEnum.OPERATION_SUCCEEDED.getStringValue());
    }

    @GetMapping("/stuOne/{stuNo}")
    public Result getStuDataByNo(@PathVariable Integer stuNo) {
        return Result.success(studentService
                .getOne(new QueryWrapper<Student>().eq(SystemConstEnum.STU_NO.getStringValue(), stuNo)));
    }

}
