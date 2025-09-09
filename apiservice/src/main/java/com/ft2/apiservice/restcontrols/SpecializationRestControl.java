package com.ft2.apiservice.restcontrols;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.SpecializationModel;
import com.ft2.apiservice.repository.SpecializationRepo;

@RestController
@RequestMapping("/api/specialization")
@CrossOrigin("*")
public class SpecializationRestControl {
    
    @Autowired
    SpecializationRepo sRepo;

    @GetMapping("/")
    List<SpecializationModel> getAll(){
        return sRepo.getAll();
    }
}
