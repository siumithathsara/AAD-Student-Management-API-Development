package com.ijse.aadStudentManagement.service.impl;

import com.ijse.aadStudentManagement.dto.SaveRecordDTO;
import com.ijse.aadStudentManagement.entity.Book;
import com.ijse.aadStudentManagement.entity.Records;
import com.ijse.aadStudentManagement.entity.Student;
import com.ijse.aadStudentManagement.enumeration.BookStatus;
import com.ijse.aadStudentManagement.repository.BookRepository;
import com.ijse.aadStudentManagement.repository.RecordsRepository;
import com.ijse.aadStudentManagement.repository.StudentRepository;
import com.ijse.aadStudentManagement.service.RecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class RecordServiceImpl implements RecordService {

   private final RecordsRepository recordsRepository;
   private final StudentRepository studentRepository;
   private final BookRepository bookRepository;

    public RecordServiceImpl(RecordsRepository recordsRepository, StudentRepository studentRepository, BookRepository bookRepository) {
        this.recordsRepository = recordsRepository;
        this.studentRepository = studentRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    @Override
    public void saveRecord(SaveRecordDTO bookDTO) throws Exception {
        log.info("Execute method Borrow Book");

        try {
            Optional<Student> optionalStudent = studentRepository.findById(bookDTO.getStudentId());
            if (!optionalStudent.isPresent()) {
                throw new Exception("Student not found");
            }
            Student student = optionalStudent.get();
            List<Long> bookIdList = bookDTO.getBookIdList();

            for(Long bookId : bookIdList) {
                Optional<Book> optionalBook = bookRepository.findById(bookId);

                if (!optionalBook.isPresent()) {
                    throw new Exception("Book not found");
                }
                Book book = optionalBook.get();
                book.setBookStatus(BookStatus.BORROWED);
                bookRepository.save(book);

                Records records = new Records();
                records.setBook(book);
                records.setStudent(student);
                recordsRepository.save(records);
            }

        }catch (Exception e){
            log.error("Exception caught");
            throw e;
        }
    }

    @Override
    public void updateRecord(long recordId) throws Exception {
       Optional<Records> optionalRecords = recordsRepository.findById(recordId);
       if(optionalRecords.isEmpty()){
           throw new Exception("Record not found");
       }
       Records records = optionalRecords.get();
       records.setReturnDate(LocalDate.now());

       recordsRepository.save(records);

       Book book  = records.getBook();
       book.setBookStatus(BookStatus.AVAILABLE);
       bookRepository.save(book);
    }
}
