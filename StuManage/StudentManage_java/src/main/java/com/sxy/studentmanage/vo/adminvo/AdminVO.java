package com.sxy.studentmanage.vo.adminvo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminVO {
    private String userName;
    private String token;
    private Integer role;
    private String phoneNumber;
    private String email;
}
