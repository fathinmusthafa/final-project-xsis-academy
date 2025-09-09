package com.ft2.apiservice.restcontrols;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.LocationModel;
import com.ft2.apiservice.repository.LocationRepo;

@RestController
@RequestMapping("api/location")
@CrossOrigin("*")
public class LocationRestControl {
    
    @Autowired
    LocationRepo locationRepo;

    @GetMapping("/list")
    public List<LocationModel> getAll(){
        return locationRepo.getAll();
    }
}
