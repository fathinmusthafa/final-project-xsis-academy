package com.ft2.apiservice.restcontrols;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ft2.apiservice.models.BiodataModel;
import com.ft2.apiservice.models.RegisterModel;
import com.ft2.apiservice.models.UserModel;
import com.ft2.apiservice.repository.BiodataRepo;
import com.ft2.apiservice.repository.RoleRepo;

@RestController
@RequestMapping("/api/biodata")
@CrossOrigin("*")
public class BiodataRestControl {

    @Autowired
    BiodataRepo br;

    @Autowired
    RoleRepo roleRepository;

    @GetMapping("/")
    public List<BiodataModel> getBio() {

        return br.getBiodata();
    }

    @GetMapping("/byid/{id}")
    public BiodataModel getBiodataById(@PathVariable long id) {
        return br.getBiodataById(id);
    }

    @PutMapping("/edt/{id}")
    public Map<String, Object> edt(@Valid @PathVariable long id, @RequestBody BiodataModel d) {
        Map<String, Object> result = new HashMap<>();
        try {
            br.edtBio(d.getFullname(), d.getMobilePhone(), id);
            result.put("result", "edit success");
            return result;
        } catch (DataIntegrityViolationException e) {
            result.put("result", "Data tidak boleh kembar :" + e);
            return result;
        }
    }

    // edit gambar
    @PutMapping("/edtimg/{id}")
    public void upload(@PathVariable long id, @RequestParam("file") MultipartFile file) throws IOException {
        String imgpath = file.getOriginalFilename();
        // String imgpath = imgpathtime.toString();
        byte[] img = file.getBytes();
        Long mb = id;
        // getByte: digunakan untuk mengubah gambar ke dalam satuan byte
        br.edtImg(img, imgpath, mb, id);
    }

    @GetMapping("/getimg/{id}")
    // responsentity : digunakan untuk set kembalian dari rest(body, header, Http
    // status)
    public ResponseEntity<?> get(@PathVariable long id) {
        BiodataModel bm = br.getBiodataById(id);
        Map<String, String> result = new HashMap<>();
        if (bm == null) {
            result.put("result", "error gambar tidak ditemukan");
            return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
        } else {
            HttpHeaders header = new HttpHeaders();
            header.setContentType(MediaType.IMAGE_JPEG);
            // header: digunakan untuk menentukan type konten atau isi dari rest yang
            // dipanggil
            return new ResponseEntity<>(bm.getImage(), header, HttpStatus.ACCEPTED);
        }
    }

    @GetMapping("/pasien")
    public List<Map<Object, Object>> getAllPasien(

            @RequestParam(value = "cari", defaultValue = "") String cari) {

        return br.getAllPasien(cari);
    }

    @PostMapping("/addPasienbio")
    public void add(@RequestBody BiodataModel d) {

        br.addPasi(d.getFullname());
    }

    @PostMapping("/pendaftaran")
    public ResponseEntity<String> registerUser(@RequestBody RegisterModel request) {

        BiodataModel biodata = request.getBiodata();
        UserModel user = request.getUser();

        String name = biodata.getFullname();
        String phone = biodata.getMobilePhone();
        String email = user.getEmail();
        String password = user.getPassword();
        Long roleId = user.getRoleId();

        if (name == null || name.isEmpty() || phone == null || phone.isEmpty() ||
                email == null || email.isEmpty() || password == null || password.isEmpty() ||
                roleId == null) {
            return ResponseEntity.badRequest().body("Data tidak lengkap");
        }

        br.pendaftaran(name, phone, email, password, roleId);

        return ResponseEntity.ok("Registrasi berhasil");
    }

    @GetMapping("/getLastIdBio")
    public long getidBioNew() {
        return br.getidBioNew();
    }
}
