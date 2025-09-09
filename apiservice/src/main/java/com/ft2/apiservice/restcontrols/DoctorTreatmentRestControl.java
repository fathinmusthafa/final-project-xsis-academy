package com.ft2.apiservice.restcontrols;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.DoctorTreatmentModel;
import com.ft2.apiservice.repository.DoctorTreatmentRepo;

@RestController
@RequestMapping("/api/doctortreatment")
@CrossOrigin("*")
public class DoctorTreatmentRestControl {
    
    @Autowired
    DoctorTreatmentRepo docterTreatmentRepo;

    @GetMapping("/")
    List<Map<Object,String>> getAll(){
        return docterTreatmentRepo.getAll();
    }

    @GetMapping("/{id}")
    List<Map<String, String>> getById(@PathVariable long id){
        return docterTreatmentRepo.getById(id);
    }

    @GetMapping("/del/{id}")
    public Map<String, Object> getTindakanForDel(@PathVariable long id){
        return docterTreatmentRepo.getTindakanForDel(id);
    }

    @PostMapping("/add")
    public Map<String,Object> add(@RequestBody DoctorTreatmentModel dtm){
        Map<String,Object>result = new HashMap<>();
        
        try {
            docterTreatmentRepo.add(dtm.getDoctorId(), dtm.getName(), dtm.getCreatedBy());
            result.put("result", "tindakan berhasil ditambahkan");
            return result;
        } catch (DataIntegrityViolationException e) {
             result.put("result", "tindakan gagal ditambahkan :"+e);
            return result;
        }
    }

    @DeleteMapping("/delete/{id}/{db}")
    public void delete(@PathVariable long id, @PathVariable long db){
        
        docterTreatmentRepo.delete(id, db);
    }
}
