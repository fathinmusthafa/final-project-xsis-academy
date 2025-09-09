package com.ft2.webservice.control;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfilCtrl {

    @GetMapping("/psl")
    public String profilShareLay() {
        return "/profil/profilShareLayout";
    }

    @GetMapping("/editImg")
    public String profilEditImg(){
        return "/profil/editImage";
    }

    @GetMapping("/previewimg")
    public String previewImg(){
        return "/profil/previewimage";
    }

    @GetMapping("/listpedit")
    public String listedit() {
        return "/profil/listProfilEdit";
    }

    @GetMapping("/listemailedit")
    public String listemailedit() {
        return "/profil/listEmailEdit";
    }

    @GetMapping("/listpassedit")
    public String listepassedit() {
        return "/profil/listPassEdit";
    }

    @GetMapping("/profilNotifSimpanEmail")
    public String editProfilAkunSimpanNt() {
        return "profil/notifikasiEmailBerhasil";
    }

    @GetMapping("/profilNotifSimpanPass")
    public String editProfilPassSimpanNt() {
        return "profil/notifikasiPassBerhasil";
    }

    @GetMapping("/pspasien")
    public String pasien() {
        return "/pasien/pasienShareLayout";
    }
}
