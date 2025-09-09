package com.ft2.apiservice.restcontrols;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.AdminModel;
import com.ft2.apiservice.repository.AdminRepo;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminRestCtrl {
    
    @Autowired
    AdminRepo repo;

    @PutMapping("/daftar")
    public void daftarAdmin(@RequestBody AdminModel a){
         repo.daftarAdmin(a.getBiodataId(),a.getCode(), a.getCreatedBy());
    }

}
