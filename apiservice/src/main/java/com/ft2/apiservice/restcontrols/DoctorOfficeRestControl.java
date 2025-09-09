package com.ft2.apiservice.restcontrols;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ft2.apiservice.repository.DoctorOfficeRepo;

@RestController
@RequestMapping("/api/doctoroffice")
@CrossOrigin("*")
public class DoctorOfficeRestControl {
    
    @Autowired
    DoctorOfficeRepo docterOfficeRepo;

    @GetMapping("/")
    List<Map<String, Object>> getAll(){
        return docterOfficeRepo.getAll();
    }

    
}
