package com.ijse.aadStudentManagement.service;

import com.ijse.aadStudentManagement.dto.StudentDTO;

public interface StudentService {

    void saveStudent(StudentDTO studentDTO);
    void updateStudent(StudentDTO studentDTO);
    void deleteStudent(long studentId) throws Exception;

}
