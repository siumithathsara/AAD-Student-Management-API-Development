package com.ijse.aadStudentManagement.entity;


import com.ijse.aadStudentManagement.enumeration.StudentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;
    private String studentName;
    private String address;
    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    @ManyToOne
    private Section section;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Records> records;

}
