package com.ft2.apiservice.restcontrols;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.MenuByRoleModel;
import com.ft2.apiservice.models.MenuModel;
// import com.ft2.apiservice.models.SubmenuModel;
import com.ft2.apiservice.repository.MenuRepo;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin("*")
public class MenuRestCtrl {
    
    @Autowired
    MenuRepo menuRp;

    @GetMapping("/")
    List<MenuModel> getAll(){
        return menuRp.getAll();
    }

    @GetMapping("/byrole")
    List<MenuByRoleModel> getAllMenuByRole(){
        return menuRp.getAllByRole();
    }

    @GetMapping("/byrole/{idr}")
    List<MenuByRoleModel> getMenuByRole(@PathVariable long idr){
        return menuRp.getByRole(idr);
    }

    @GetMapping("/getsubmenu/{idr}")
    List<MenuByRoleModel> getSubmenuById(@PathVariable long idr){
        return menuRp.getSubmenuById(idr);
    }

    @GetMapping("/gettoggle/{idr}")
    List<Map<String,Object>> getToggle(@PathVariable long idr){
        return menuRp.getToggleParent(idr);
    }
}
