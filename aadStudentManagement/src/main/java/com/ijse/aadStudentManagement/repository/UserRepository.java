package com.ijse.aadStudentManagement.repository;

import com.ijse.aadStudentManagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
