package com.ijse.aadStudentManagement.service;

import com.ijse.aadStudentManagement.dto.SaveRecordDTO;

public interface RecordService {

    void saveRecord(SaveRecordDTO bookDTO) throws Exception;
    void  updateRecord(long recordId) throws Exception;
}
