package com.sxy.studentmanage.vo.model;

import lombok.Data;

import java.util.List;
@Data
public class SlideVerifyReq {
    private String token;
    private int x;
    private List<TrailPoint> trail;

}