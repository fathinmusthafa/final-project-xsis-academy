package com.ft2.webservice.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HakAksesCtrl {

    @GetMapping("/hak")
    public String hak(){
        return "/HakAkses/hakakses";
    }
    


}
