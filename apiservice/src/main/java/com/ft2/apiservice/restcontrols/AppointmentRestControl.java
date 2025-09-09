package com.ft2.apiservice.restcontrols;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.repository.AppointmentRepo;

@RestController
@RequestMapping("/api/appointment")
@CrossOrigin("*")
public class AppointmentRestControl {
    
    @Autowired
    AppointmentRepo appointmentRepo;

    @GetMapping("/{id}")
    Map<String, Object> getJanji(@PathVariable long id){
        return appointmentRepo.getJanji(id);
    }
}
