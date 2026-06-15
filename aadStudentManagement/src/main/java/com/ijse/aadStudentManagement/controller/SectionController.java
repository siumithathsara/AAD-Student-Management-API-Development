package com.ijse.aadStudentManagement.controller;

import com.ijse.aadStudentManagement.constant.CommonResponse;
import com.ijse.aadStudentManagement.dto.SectionDTO;
import com.ijse.aadStudentManagement.service.SectionService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import static com.ijse.aadStudentManagement.constant.ResponseMessage.SUCCESS_MESSAGE;
import static com.ijse.aadStudentManagement.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v3/sections")
public class SectionController {

    private final SectionService sectionService;

    public SectionController(SectionService sectionService) {
        this.sectionService = sectionService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveSection(@RequestBody SectionDTO sectionDTO) {
        sectionService.saveSection(sectionDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateSection(@RequestBody SectionDTO sectionDTO) {
        sectionService.updateSection(sectionDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }
}
