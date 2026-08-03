package com.sxy.studentmanage.vo.pagevo;

import lombok.Data;

import java.util.List;

@Data
public class PageVO<T> {
    private Long total; // 总记录数
    private List<T> PageList; // 数据

}
