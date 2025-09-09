package com.ft2.apiservice.restcontrols;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.CurrentDoctorSpecialization;
import com.ft2.apiservice.repository.CurrentDoctorSpecializationRepo;


@RestController
@RequestMapping("/api/doctorspecialization")
@CrossOrigin("*")
public class CurrentDoctorSpecializationRestControl {
    
    @Autowired
    CurrentDoctorSpecializationRepo cdsr;

    @GetMapping("/")
    List<CurrentDoctorSpecialization> getAll(){
        return cdsr.getAll();
    }

    @GetMapping("/{id}")
    Map<String, Object> getById(@PathVariable long id){
        return cdsr.getById(id);
    }

    @PostMapping("/add")
    public Map<String,Object> add(@RequestBody CurrentDoctorSpecialization cds){
        Map<String,Object>result = new HashMap<>();
        
        try {
            cdsr.add(cds.getDoctorId(), cds.getSpecializationId(), cds.getCreatedBy());
            result.put("result", "spesialisasi berhasil ditambahkan");
            return result;
        } catch (DataIntegrityViolationException e) {
             result.put("result", "spesialsasi gagal ditambahkan :"+e);
            return result;
        }
    }

    @PutMapping("/edit/{id}")
    public Map<String, Object> edit(@Valid @PathVariable long id
                            ,@RequestBody CurrentDoctorSpecialization cds){
        Map<String, Object> result = new HashMap<>();
        try {
            cdsr.edit(cds.getDoctorId(), cds.getSpecializationId(), cds.getModifiedBy(), id);
            result.put("result", "spesialisasi berhasil diubah");
            return result;
        } catch (DataIntegrityViolationException e) {
             result.put("result", "spesialsasi gagal diubah :"+e);
            return result;
        }
    }
}
