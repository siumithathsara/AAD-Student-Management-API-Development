package com.ijse.aadStudentManagement.dto;

import com.ijse.aadStudentManagement.enumeration.StudentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {

    private long studentId;
    private String studentName;
    private String address;
    private StudentStatus status;

    private long sectionId;

    public StudentDTO(long sectionId, String address, String studentName) {
        this.sectionId = sectionId;
        this.address = address;
        this.studentName = studentName;
    }
}
