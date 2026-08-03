package com.sxy.studentmanage.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.sxy.studentmanage.constant.ValidMessage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
@TableName(ValidMessage.ADMIN)
public class Admin implements Serializable {
    private Long workerId;
    private String userName;
    private String password;
    private Integer role; // 1 管理员 2 班主任 3 老师 4 学生
    private String phoneNumber;
    private String email;
}
