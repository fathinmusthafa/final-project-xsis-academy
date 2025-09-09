package com.ft2.apiservice.restcontrols;

import java.util.HashMap;
import java.util.Map;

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

import com.ft2.apiservice.models.RoleJoinBiodataModel;
import com.ft2.apiservice.models.RoleModel;
import com.ft2.apiservice.repository.HakAksesRepo;

@RestController
@RequestMapping("/api/hakAkses")
@CrossOrigin("*")
public class HakAksesCtrl {

    @Autowired
    HakAksesRepo repo;

    @GetMapping("/hak")
    public Page<RoleJoinBiodataModel> getAllRole(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "3") int size,
            @RequestParam(value = "cari", defaultValue = "") String cari) {
        Pageable pageable = PageRequest.of(page, size);
        return repo.getAllRole(pageable, cari);
    }

    @GetMapping("/byid/{id}")
    public RoleModel getRelationRoleById(@PathVariable long id) {
        return repo.getRelationRoleById(id);
    }

    @PostMapping("/add")
    public Map<String, Object> addRole(@RequestBody RoleModel rm) {
        Map<String, Object> result = new HashMap<>();
        // error unique
        try {
            repo.addRole(rm.getName(), rm.getCode(), rm.getCreatedBy());
            result.put("result", "Add Success");
        } catch (Exception e) {
            result.put("result", "Data tidak boleh kemabar");
            return result;
        }
        return result;
    }

    // @PutMapping("/edit/{id}")
    // public Map<String, Object> editRole(@PathVariable long id,
    //                                     @RequestBody RoleModel rm) {
    //     Map<String, Object> result = new HashMap<>();
    //     // error unique
    //     try {
    //         repo.editRole(rm.getName(), rm.getCode(), id, rm.getModifiedBy());
    //         result.put("result", "Add Success");
    //     } catch (Exception e) {
    //         result.put("result", "Data tidak boleh kemabar");
    //         return result;
    //     }
    //     return result;
    // }
    @PutMapping("/edit/{id}")
public Map<String, Object> editRole(@PathVariable long id, @RequestBody RoleModel rm) {
    Map<String, Object> result = new HashMap<>();
    try {
        repo.editRole(rm.getName(), rm.getCode(), id, rm.getModifiedBy());
        result.put("result", "Edit Success");
    } catch (Exception e) {
        result.put("result", "Data tidak boleh kemabar");
    }
    return result;
}

    @DeleteMapping("/dlt/{id}/{dl}")
    public void dltById(@PathVariable long id,
            @PathVariable long dl) {
        repo.dltByid(id, dl);
    }

}
