package com.ft2.apiservice.restcontrols;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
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

import com.ft2.apiservice.models.CustomerRelationModel;
import com.ft2.apiservice.repository.CustomerRelationRepo;

@RestController
@RequestMapping("/api/customerRelation")
@CrossOrigin("*")
public class CustomerRelationRestCntrl {
    
    @Autowired
    CustomerRelationRepo crp;

    @GetMapping("/")
    public List<CustomerRelationModel> getAllSearch(
        @RequestParam(value = "cari", defaultValue = "")String cari){
            return crp.getAllSearch(cari);
        }

    @GetMapping("/getAllrPasien")
    public List<CustomerRelationModel> getRelation(){
        return crp.getRelasiPasien();
    }

    @GetMapping("/byid/{id}")
    public CustomerRelationModel getRelationById(@PathVariable long id){
        return crp.getRelationById(id);
    }

    @PostMapping("/add")
    public void add(@RequestBody CustomerRelationModel d){
       
        crp.addrelation(d.getName(),d.getCreatedBy());;
    }

    @PutMapping("/edt/{id}")
    public void editrelation(@PathVariable long id, @RequestBody CustomerRelationModel  d){
       
        crp.editrelation(d.getName(), id, d.getModifiedBy());
        }

    // @PutMapping("/edt/{id}")
    // public Map<String,Object> edt(@Valid @PathVariable long id, @RequestBody CustomerRelationModel d){
    //         Map<String, Object> result = new HashMap<>();
    //     try{
    //         crp.edt(d.getName(), id, d.getModifiedBy());
    //         result.put("result", "edit success");
    //         return result;
    //     }catch (DataIntegrityViolationException e){
    //         result.put("result", "Data tidak boleh kembar :" + e);
    //         return result;

    //     }
    // }

      @DeleteMapping("/dlt/{id}")
    public void dltrelation(@PathVariable long id ){
       
        crp.dltrelation(id);
    }

}
