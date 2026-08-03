package com.sxy.studentmanage.dto.student;

import com.sxy.studentmanage.constant.ValidMessage;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class StuExportRequest {
    @NotEmpty(message = ValidMessage.STU_SELECT_DATA_EMPTY)
    private List<StuExportDTO> stuExportDTOList;
}