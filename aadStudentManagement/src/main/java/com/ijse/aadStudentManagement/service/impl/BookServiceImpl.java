package com.ijse.aadStudentManagement.service.impl;

import com.ijse.aadStudentManagement.dto.BookDTO;
import com.ijse.aadStudentManagement.entity.Book;
import com.ijse.aadStudentManagement.enumeration.BookStatus;
import com.ijse.aadStudentManagement.repository.BookRepository;
import com.ijse.aadStudentManagement.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void saveBook(BookDTO bookDTO) {
       log.info("Execute method saveBook");

       try{
           Book book = new Book();
           book.setBookName(bookDTO.getBookName());
           book.setBookStatus(BookStatus.AVAILABLE);

           bookRepository.save(book);
       }catch(Exception e){
           log.error("Error in method saveBook"+e.getMessage());
           throw e;
       }
    }

    @Override
    public void updateBook(BookDTO bookDTO) {
        log.info("Execute method updateBook");

        try{
            Optional<Book> optionalBook = bookRepository.findById(bookDTO.getBookId());
            if(!optionalBook.isPresent()){
                log.error("Error in method updateBook");
            }
            Book book = optionalBook.get();
            book.setBookName(bookDTO.getBookName());
            book.setBookStatus(bookDTO.getBookStatus());
            bookRepository.save(book);

        }catch(Exception e){
            log.error("Error in method updateBook"+e.getMessage());
            throw e;
        }
    }
}
