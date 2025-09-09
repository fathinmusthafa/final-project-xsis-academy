package com.ft2.apiservice.restcontrols;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ft2.apiservice.configs.MailConfig;
import com.ft2.apiservice.models.tokenModel;
import com.ft2.apiservice.repository.TokenRepo;

@RestController
@RequestMapping("/api/email")
@CrossOrigin("*")
public class EmailRestCtrl {

    @Autowired
    private MailConfig mc;

    @Autowired
    private TokenRepo tr;

    // @PostMapping("/kirim-ulang")
    // public String kirimUlangEmail(@RequestBody Map<String, String> rb) {
    //     String tujuan = rb.get("tujuan");
    //     String subject = "Kode OTP Anda";
    //     String isi = generateOTP(); // Menghasilkan kode OTP baru

    //     // Set isExpired menjadi true untuk token sebelumnya
    //     tokenModel previousToken = tr.findByEmailAndUsedFor(tujuan);
    //     if (previousToken != null) {
    //         previousToken.setExpired(true); // Mengatur token sebelumnya sebagai kedaluwarsa
    //         tr.save(previousToken); // Simpan pembharuan
    //     }

    //     // Simpan token baru dengan waktu kedaluwarsa
    //     tokenModel newToken = new tokenModel();
    //     newToken.setEmail(tujuan);
    //     newToken.setToken(isi);
    //     newToken.setExpiredOn(LocalDateTime.now().plusMinutes(10)); // Masa berlaku 10 menit
    //     newToken.setUsedFor("OTP");
    //     tr.save(newToken);

    //     mc.kirim(tujuan, subject, isi); // Mengirim email dengan kode OTP

    //     return isi;
    // }

    @PostMapping("/kirim-ulang")
    public String kirimUlangEmail2(@RequestBody Map<String, String> rb) {
        String tujuan = rb.get("tujuan");
        String subject = "Kode OTP Anda";
        String isi = generateOTP(); // Menghasilkan kode OTP baru
    
        // Mencari token sebelumnya
        List<tokenModel> previousTokens = tr.findByEmailAndUsedFor(tujuan, "OTP");
    
        // Menandai semua token sebelumnya sebagai expired
        for (tokenModel previousToken : previousTokens) { //  loop for-each : untuk memisah setiap token yang di kirim 
            previousToken.setExpired(true); // Mengatur token sebelumnya sebagai kedaluwarsa
            tr.save(previousToken); // Simpan pembaruan
        }
    
        // Simpan token baru dengan waktu kedaluwarsa
        tokenModel newToken = new tokenModel();
        newToken.setEmail(tujuan);
        newToken.setToken(isi);
        newToken.setExpiredOn(LocalDateTime.now().plusMinutes(10)); // Masa berlaku 10 menit
        newToken.setUsedFor("OTP");
        tr.save(newToken);
    
        mc.kirim(tujuan, subject, isi); // Mengirim email dengan kode OTP
    
        return isi;
    }

    @PostMapping("/kirim2")
    public String kirimEmail2(@RequestBody Map<String, String> rb) {
        String tujuan = rb.get("tujuan");
        String subject = "Kode OTP Anda";
        String isi = generateOTP(); // Menghasilkan kode OTP baru

        // Simpan token dengan waktu kedaluwarsa
        tokenModel token = new tokenModel();
        token.setEmail(tujuan);
        token.setToken(isi);
        token.setExpiredOn(LocalDateTime.now().plusMinutes(10)); // Masa berlaku 10 menit
        token.setUsedFor("OTP");
        tr.save(token);

        mc.kirim(tujuan, subject, isi); // Mengirim email dengan kode OTP

        return isi;
    }

    @PostMapping("/kirim")
    public String kirimEmail(@RequestBody Map<String, String> rb) {
        String tujuan = rb.get("tujuan");
        String subject = "Kode OTP Anda";
        String isi = generateOTP(); // Menghasilkan kode OTP baru

        // Simpan token dengan waktu kedaluwarsa
        tokenModel token = new tokenModel();
        token.setEmail(tujuan);
        token.setToken(isi);
        token.setExpiredOn(LocalDateTime.now().plusMinutes(10)); // Masa berlaku 10 menit
        token.setUsedFor("OTP");
        tr.save(token);

        mc.kirim(tujuan, subject, isi); // Mengirim email dengan kode OTP

        return isi;
    }

    private String generateOTP() {
        // Panjang kode OTP yang diinginkan
        int length = 6;

        // Karakter yang diizinkan
        String huruf = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

        // Membuat StringBuilder untuk menyusun kode OTP
        StringBuilder sb = new StringBuilder(length);

        // SecureRandom untuk menghasilkan huruf acak yang aman
        SecureRandom random = new SecureRandom();

        // Mengisi StringBuilder dengan huruf acak
        for (int i = 0; i < length; i++) {
            // Memilih huruf acak dari numbers
            int index = random.nextInt(huruf.length());
            char randomChar = huruf.charAt(index);
            sb.append(randomChar);
        }

        return sb.toString();
    }

}
