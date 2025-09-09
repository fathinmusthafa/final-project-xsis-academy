package com.ft2.apiservice.restcontrols;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.RoleModel;
import com.ft2.apiservice.repository.RoleRepo;

@RestController
@RequestMapping("/api/role")
@CrossOrigin("*")
public class RoleRestCtrl {
    
    @Autowired
    RoleRepo repo;

    @GetMapping("/getrole")
    public List<RoleModel> getrole(){
        return repo.getAllRole();
    }
}
