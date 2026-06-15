package com.ijse.aadStudentManagement.repository;

import com.ijse.aadStudentManagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
