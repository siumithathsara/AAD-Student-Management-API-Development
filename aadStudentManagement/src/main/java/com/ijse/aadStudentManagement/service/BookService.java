package com.ijse.aadStudentManagement.service;

import com.ijse.aadStudentManagement.dto.BookDTO;

public interface BookService {

    void saveBook(BookDTO bookDTO);
    void updateBook(BookDTO bookDTO);
}
