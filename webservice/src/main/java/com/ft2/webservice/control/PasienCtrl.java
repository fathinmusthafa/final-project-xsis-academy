package com.ft2.webservice.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class PasienCtrl {

    @GetMapping("/modalTambahPas")
    public String modaltambah() {
        return "/pasien/listTambah";
    }

    @GetMapping("/modalHapusPas")
    public String modalhapuspasien() {
        return "/pasien/modalPasienHapus";
    }

    @GetMapping("/hubunganpasien")
    public String hubunganPasien(){
        return "/pasien/hubunganPasienShareLayout";
    }

        @GetMapping("/modalTambahHubPas")
    public String modaltambahHubPas() {
        return "/pasien/modalTambahHubunganPasien";
    }
    @GetMapping("/modalEditPas")
    public String modaleditPas() {
        return "/pasien/listEdit";
    }
    
        @GetMapping("/modalEditHubPas")
    public String modaleditHubPas() {
        return "/pasien/modalEditHubunganPasien";
    }

      @GetMapping("/modalHapusHubPas")
    public String modalhapusHubPas() {
        return "/pasien/modalHapusHubunganPasien";
    }
}
