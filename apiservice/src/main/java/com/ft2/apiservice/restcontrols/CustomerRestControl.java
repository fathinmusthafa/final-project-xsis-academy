package com.ft2.apiservice.restcontrols;

import java.util.HashMap;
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

import com.ft2.apiservice.models.CustomerModel;
import com.ft2.apiservice.repository.CustomerRepo;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin("*")
public class CustomerRestControl {
    @Autowired
    CustomerRepo cr;

    @GetMapping("/byid/{id}")
    public CustomerModel getCostumerById(@PathVariable long id) {
        return cr.getCustomerById(id);
    }

    @PutMapping("/edt/{id}")
    public Map<Object, Object> edt(@Valid @PathVariable long id, @RequestBody CustomerModel d) {
        Map<Object, Object> result = new HashMap<>();
        try {
            cr.edtCustomer(d.getDob(), id);
            result.put("result", "edit success");
            return result;
        } catch (DataIntegrityViolationException e) {
            result.put("result", "Data tidak boleh kembar :" + e);
            return result;
        }
    }

    @PostMapping("/addPasiencus")
    public void add(@RequestBody CustomerModel d) {

        cr.addPasien2(d.getBiodataId(), d.getDob(), d.getGender(), d.getBloodGroupId(), d.getRhesusType(),
                d.getHeight(), d.getWeight());
    }

    @PutMapping("/daftar")
    public void daftarCustomer(@RequestBody CustomerModel cm){
        cr.daftarCustomer(cm.getBiodataId(), cm.getCreatedBy());
    }

}
