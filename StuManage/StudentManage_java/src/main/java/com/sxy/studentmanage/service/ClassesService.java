package com.sxy.studentmanage.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sxy.studentmanage.pojo.Classes;
import com.sxy.studentmanage.vo.classvo.ClassSelVO;
import com.sxy.studentmanage.vo.classvo.ClassesVO;


import java.util.List;

public interface ClassesService extends IService<Classes> {

    List<ClassSelVO> getSelList();

    List<ClassesVO> getClasses();
}
