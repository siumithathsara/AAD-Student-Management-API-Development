package com.ijse.aadStudentManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaveRecordDTO {

    private long studentId;
    private List<Long> bookIdList;
    private LocalDate borrowDate;
}
