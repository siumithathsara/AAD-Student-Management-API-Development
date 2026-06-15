package com.ijse.aadStudentManagement.service.impl;

import com.ijse.aadStudentManagement.dto.StudentDTO;
import com.ijse.aadStudentManagement.entity.Section;
import com.ijse.aadStudentManagement.entity.Student;
import com.ijse.aadStudentManagement.enumeration.StudentStatus;
import com.ijse.aadStudentManagement.repository.SectionRepository;
import com.ijse.aadStudentManagement.repository.StudentRepository;
import com.ijse.aadStudentManagement.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SectionRepository sectionRepository;

    public StudentServiceImpl(StudentRepository studentRepository, SectionRepository sectionRepository) {
        this.studentRepository = studentRepository;
        this.sectionRepository = sectionRepository;
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        log.info("Execute method SaveStudent");

        try{
            Student  student = new Student();
            student.setStudentName(studentDTO.getStudentName());
            student.setAddress(studentDTO.getAddress());
            student.setStatus(StudentStatus.ACTIVE);

            Optional<Section> optionalSection = sectionRepository.findById(studentDTO.getSectionId());
            if(!optionalSection.isPresent()){
                log.info("Section not found");
            }
            Section section = optionalSection.get();
            student.setSection(section);

            studentRepository.save(student);

        }catch(Exception ex){
            log.error("Execption error"+ex.getMessage());
            throw ex;
        }
    }

    @Override
    public void updateStudent(StudentDTO studentDTO) {

        log.info("Execute method UpdateStudent");
        try {
            Optional<Student> studentOptional = studentRepository.findById(studentDTO.getStudentId());
            if(!studentOptional.isPresent()){
                log.error("Student not found");
            }
            Student  student = studentOptional.get();
            student.setStudentName(studentDTO.getStudentName());
            student.setAddress(studentDTO.getAddress());
            student.setStatus(studentDTO.getStatus());

            Optional<Section> optionalSection = sectionRepository.findById(studentDTO.getSectionId());
            if(!optionalSection.isPresent()){
                log.info("Section not found");
            }
            Section section = optionalSection.get();
            student.setSection(section);

            studentRepository.save(student);

        }catch(Exception ex){
            log.error("Execption error"+ex.getMessage());
            throw ex;
        }
    }

    @Override
    public void deleteStudent(long studentId) throws Exception {


        log.info("Execute method DeleteStudent");
        try {
            Optional<Student> studentOptional = studentRepository.findById(studentId);
            if(!studentOptional.isPresent()){
                throw new Exception("Student not found");
            }
            Student  student = studentOptional.get();

            student.setStatus(StudentStatus.INACTIVE);

            studentRepository.save(student);
        }catch(Exception ex){
            log.error("Execption error"+ex.getMessage());
            throw ex;
        }
    }
}
