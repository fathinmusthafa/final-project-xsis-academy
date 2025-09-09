package com.ft2.webservice.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CariDokterControl {
    
    @GetMapping("/caridokter")
    public String list(){
        return "/dokter/caridokter";
    }

    @GetMapping("/dokter")
    public String hasilcari(){
        return "/dokter/hasilpencariandokter";
    }

    @GetMapping("/profildokter")
    public String profilDokter(){
        return "/dokter/dokterProfilShareLayout";
    }

    @GetMapping("/detaildokter")
    public String detailDokter(){
        return "/dokter/detailDokter";
    }
        
    @GetMapping("/ubahimagedokter")
    public String ubahImageDokter(){
        return "/dokter/ubahImage";
    }
}
