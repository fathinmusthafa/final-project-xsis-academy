package com.ft2.webservice.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpesialisasiDokterCtrl {
    
    @GetMapping("/spesialisasidokter")
    public String spesialisasidokter(){
        return "/dokter/spesialisasiDokterShareLayout";
    }

    @GetMapping("/modalTambahSD")
    public String modaltambahsd() {
        return "/dokter/modalTambahSpesialisasiDokter";
    }

    
        @GetMapping("/modalEditSD")
    public String modaleditsd() {
        return "/dokter/modalEditSpesialisasiDokter";
    }

      @GetMapping("/modalHapusSD")
    public String modalhapusSD() {
        return "/dokter/modalHapusSpesialisasiDokter";
    }
}
