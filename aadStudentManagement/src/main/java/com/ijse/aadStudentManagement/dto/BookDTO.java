package com.ijse.aadStudentManagement.dto;

import com.ijse.aadStudentManagement.enumeration.BookStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {

    private long bookId;
    private String bookName;
    private BookStatus bookStatus;
}
