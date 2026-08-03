package com.sxy.studentmanage.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sxy.studentmanage.constant.ValidMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
@TableName(ValidMessage.GRADE)
public class Grade implements Serializable {
  /*  // 年级编号
    @TableId(type = IdType.AUTO)
    private Integer gradeNo;
    // 年级名称
    private String gradeName;
    // 描述
    private String detail;
*/
  @TableId(type = IdType.AUTO)
  private Integer gradeNo;
  // 年级名称 高一 高二 高三
  private String gradeName;

}
