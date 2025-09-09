package com.ft2.apiservice.restcontrols;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.DoctorModel;
import com.ft2.apiservice.repository.DoctorRepo;

@RestController
@RequestMapping("/api/doctor")
@CrossOrigin("*")
public class DoctorRestCtrl {
    
    @Autowired
    DoctorRepo repo;

    @PutMapping("/daftar")
    public void daftarDoctor(@RequestBody DoctorModel dm){
        repo.daftarDoctor(dm.getBiodataId(), dm.getCreatedBy());
    }

}
