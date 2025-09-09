package com.ft2.apiservice.restcontrols;



import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.CariDokterModel;
import com.ft2.apiservice.models.DoctorProfileModel;
import com.ft2.apiservice.repository.CariDokterRepo;
import com.ft2.apiservice.repository.DoctorProfileRepo;

@RestController
@RequestMapping("api/caridokter")
@CrossOrigin("*")
public class CariDokterRestControl {
    
    @Autowired
    CariDokterRepo cariDokterRepo;

    @Autowired
    DoctorProfileRepo doctorProfileRepo;

    @GetMapping("/")
    public Page<CariDokterModel> getAll(
        @RequestParam(value = "page", defaultValue = "0") int page,
        @RequestParam(value = "size", defaultValue = "4") int size,
        @RequestParam(value = "nama") Optional<String> nama,
        @RequestParam(value = "spesialisasi") Long spesialisasi,
        @RequestParam(value = "loc") Optional<Long> loc,
        @RequestParam(value = "tindakan") Optional<String> tindakan
    ){
        
        Pageable pageable = PageRequest.of(page, size);
        return cariDokterRepo.getAll(pageable, spesialisasi, nama, loc, tindakan);
    }

    // @GetMapping("/")
    // public Page<CariDokterModel> getAll(
    //     @RequestParam(value = "page", defaultValue = "0") int page,
    //     @RequestParam(value = "size", defaultValue = "4") int size,
    //     @RequestBody RequestFilter rf
    // ){
        
    //     Pageable pageable = PageRequest.of(page, size);
    //     return cariDokterRepo.getAll(pageable, rf.getSpesialisasi(), rf.getNama(), rf.getLoc(), rf.getTindakan());
    // }


    @GetMapping("/office/{id}")
    List<Map<String, Object>> getOfficeById(@PathVariable long id){
        return cariDokterRepo.getOfficeById(id);
    }

    @GetMapping("/schedule/{id}")
    List<Map<String, Object>> getScheduleById(@PathVariable long id){
        return cariDokterRepo.getScheduleById(id);
    }

    @GetMapping("/experience/{id}")
    Map<String, Object> getExperience(@PathVariable long id){
        return cariDokterRepo.getExperience(id);
    }

    @GetMapping("/profil/{id}")
    DoctorProfileModel getProfilDoctor(@PathVariable long id){
        return doctorProfileRepo.getProfileDoctor(id);
    }

    @GetMapping("/praktek/{id}")
    List<Map<String, Object>> getPraktekDokterById(@PathVariable long id){
        return doctorProfileRepo.getPraktekDokterById(id);
    }

    @GetMapping("/pendidikan/{id}")
    List<Map<String, Object>> getPendidikanDokterById(@PathVariable long id){
        return doctorProfileRepo.getPendidikanDokterById(id);
    }

    // @GetMapping("/{id}")
    // Map<String, Object> getChatById(@PathVariable long id){
    //     return doctorProfileRepo.getChatById(id);
    // }
}
