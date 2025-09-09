package com.ft2.apiservice.restcontrols;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ft2.apiservice.models.SpecializationModel;
import com.ft2.apiservice.repository.SpesialisasiDokterRepo;

@RestController
@RequestMapping("/api/spesialisasiDokter")
@CrossOrigin("*")
public class SpesialisasiDokterRestCtrl {
    @Autowired
    SpesialisasiDokterRepo sdr;

     @GetMapping("/")
    public Page<SpecializationModel> getAllSearch(
        @RequestParam(value = "page", defaultValue = "0") int page,
        @RequestParam(value = "size", defaultValue = "3") int size,
        @RequestParam(value = "cari", defaultValue = "")String cari){
            Pageable pageable = PageRequest.of(page, size);
            return sdr.getAllSD(pageable, cari);
        }

         @GetMapping("/byid/{id}")
    public SpecializationModel getRelationSDById(@PathVariable long id){
        return sdr.getRelationSDById(id);
    }

     @PostMapping("/add")
    public void add(@RequestBody SpecializationModel d){
       
        sdr.addSDrelation(d.getName(),d.getCreatedBy());
    }

    @PutMapping("/edt/{id}")
    public void editSDrelation(@PathVariable long id, @RequestBody SpecializationModel  d){
       
        sdr.editSDrelation(d.getName(), id, d.getModifiedBy());
        }

        @DeleteMapping("/dlt/{id}")
    public void dltSDrelation(@PathVariable long id ){
       
        sdr.dltSDrelation(id);
    }
}
