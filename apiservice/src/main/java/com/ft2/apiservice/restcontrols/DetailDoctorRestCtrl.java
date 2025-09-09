package com.ft2.apiservice.restcontrols;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.models.DetailDoctorModel;
import com.ft2.apiservice.repository.DetailDoctorRepo;

@RestController
@RequestMapping("/api/detaildoctor")
@CrossOrigin("*")
public class DetailDoctorRestCtrl {
    
    @Autowired
    DetailDoctorRepo detailDocRepo;

    @GetMapping("/getbyid/{id}")
    public DetailDoctorModel getByDoctorId(@PathVariable long id){
        return detailDocRepo.getByDoctorId(id);
    }

    @GetMapping("/tindakan/{id}")
    public List<Map<String, String>> getTindakanById(@PathVariable long id){
        return detailDocRepo.getTindakanById(id);
    }

    @GetMapping("/pendidikan/{id}")
    public List<Map<String, Object>> getPendidikanById(@PathVariable long id){
        return detailDocRepo.getPendidikanById(id);
    }

    @GetMapping("/praktek/{id}")
    public List<Map<String, Object>> getPraktekById(@PathVariable long id){
        return detailDocRepo.getPraktekById(id);
    }
    
    @GetMapping("/lokpraktek/{id}")
    public List<Map<String, Object>> getLokasiPraktek(@PathVariable long id){
        return detailDocRepo.getLokasiPraktek(id);
    }

    @GetMapping("/jadwal/{id}/{idmed}")
    public List<Map<String, Object>> getJadwal(@PathVariable long id, @PathVariable long idmed){
        return detailDocRepo.getJadwal(id, idmed);
    }

    @GetMapping("/getimg/{id}")
    // responsentity : digunakan untuk set kembalian dari rest(body, header, Http
    // status)
    public ResponseEntity<?> get(@PathVariable long id) {
        DetailDoctorModel ddm = detailDocRepo.getByDoctorId(id);
        Map<String, String> result = new HashMap<>();
        if (ddm == null) {
            result.put("result", "error gambar tidak ditemukan");
            return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
        } else {
            HttpHeaders header = new HttpHeaders();
            header.setContentType(MediaType.IMAGE_JPEG);
            // header: digunakan untuk menentukan type konten atau isi dari rest yang
            // dipanggil
            return new ResponseEntity<>(ddm.getImage(), header, HttpStatus.ACCEPTED);
        }
    }

    @GetMapping("/online/{id}")
    public List<Map<String, Object>> jadwalOnline(@PathVariable long id){
        return detailDocRepo.jadwalOnline(id);
    }

    @GetMapping("/harga/{id}")
    public Map<String, Object> getHarga(@PathVariable long id){
        return detailDocRepo.getHargaByFaskes(id);
    }
}
