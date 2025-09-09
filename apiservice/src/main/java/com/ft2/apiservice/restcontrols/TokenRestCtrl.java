package com.ft2.apiservice.restcontrols;



import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.tokenModel;
import com.ft2.apiservice.repository.TokenRepo;

@RestController
@RequestMapping("/api/token")
@CrossOrigin("*")
public class TokenRestCtrl {
    
    @Autowired
    private TokenRepo repo;

    // @PostMapping("/addtoken")
    // public Map<String, Object> token(@RequestBody tokenModel tm){
    //      Map<String, Object> result = new HashMap<>();
         
    //      if (tm.getToken() == null || tm.getToken().isEmpty()) {
    //         result.put("result", "Token tidak boleh kosong");
    //     } else {
    //         repo.addToken();
    //         result.put("result", "Add Token Success");
    //     }
    //     return result;
    // }

    @PostMapping("/addtoken")
    public List<tokenModel> token(@RequestBody tokenModel tm){
          
        return repo.addToken();
    }

    @PostMapping("/addtoken2")
    public List<tokenModel> token2(@RequestBody tokenModel tm){
          
        return repo.addToken2();
    }    

}
