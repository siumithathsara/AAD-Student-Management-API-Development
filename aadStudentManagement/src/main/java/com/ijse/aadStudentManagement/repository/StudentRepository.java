package com.ijse.aadStudentManagement.repository;

import com.ijse.aadStudentManagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
