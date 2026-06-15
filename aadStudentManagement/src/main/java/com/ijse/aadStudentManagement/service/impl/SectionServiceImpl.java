package com.ijse.aadStudentManagement.service.impl;

import com.ijse.aadStudentManagement.dto.SectionDTO;
import com.ijse.aadStudentManagement.entity.Section;
import com.ijse.aadStudentManagement.entity.Student;
import com.ijse.aadStudentManagement.repository.SectionRepository;
import com.ijse.aadStudentManagement.service.SectionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class SectionServiceImpl implements SectionService {

    private final SectionRepository sectionRepository;

    public SectionServiceImpl(SectionRepository sectionRepository) {
        this.sectionRepository = sectionRepository;
    }

    @Override
    public void saveSection(SectionDTO sectionDTO) {
        log.info("Execute method saveSection");

        try{
            Section section = new Section();
            section.setSectionName(sectionDTO.getSectionName());

            sectionRepository.save(section);

        }catch(Exception e){
            log.error("Exception caught while saving section", e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateSection(SectionDTO sectionDTO) {

        log.info("Execute method updateSection");
        try{

            Optional<Section> optionalSection = sectionRepository.findById(sectionDTO.getSectionId());
            if(!optionalSection.isPresent()){
                log.error("Section not found");
            }
            Section section = optionalSection.get();
            section.setSectionName(sectionDTO.getSectionName());

            sectionRepository.save(section);

        }catch(Exception e){
            log.error("Exception caught while updating section", e.getMessage());
            throw e;
        }
    }
}
