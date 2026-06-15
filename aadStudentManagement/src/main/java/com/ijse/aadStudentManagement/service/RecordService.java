package com.ijse.aadStudentManagement.service;

import com.ijse.aadStudentManagement.dto.BookDTO;
import com.ijse.aadStudentManagement.dto.BorrowBookDTO;

public interface RecordService {

    void borrowBook(BorrowBookDTO bookDTO) throws Exception;
}
