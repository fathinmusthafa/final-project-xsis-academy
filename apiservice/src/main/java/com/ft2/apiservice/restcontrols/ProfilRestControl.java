package com.ft2.apiservice.restcontrols;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.ProfilModel;
import com.ft2.apiservice.repository.ProfilRepo;

@RestController
@RequestMapping("/api/profil")
@CrossOrigin("*")
public class ProfilRestControl {

    @Autowired
    ProfilRepo repo;

    @GetMapping("/byid/{id}")
    public ProfilModel getById(@PathVariable long id) {
        return repo.getById(id);
    }
}
