package com.ijse.aadStudentManagement.controller;


import com.ijse.aadStudentManagement.constant.CommonResponse;
import com.ijse.aadStudentManagement.dto.SaveRecordDTO;
import com.ijse.aadStudentManagement.service.RecordService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import static com.ijse.aadStudentManagement.constant.ResponseMessage.SUCCESS_MESSAGE;
import static com.ijse.aadStudentManagement.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v3/records")
public class RecordController {

    private final RecordService recordService;

    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveRecord(@RequestBody SaveRecordDTO bookDTO) throws Exception{
        recordService. saveRecord(bookDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }

    @PutMapping( value = "/{recordId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateRecord(@PathVariable long recordId) throws Exception {
        recordService.updateRecord(recordId);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }
}
