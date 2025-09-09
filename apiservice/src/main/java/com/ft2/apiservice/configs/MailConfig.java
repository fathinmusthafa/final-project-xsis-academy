package com.ft2.apiservice.configs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class MailConfig {
    
    @Autowired
    private JavaMailSender jms;

    public void kirim(String tujuan, String subject, String isi){
        SimpleMailMessage pesan = new SimpleMailMessage();
        pesan.setTo(tujuan);
        pesan.setSubject(subject);
        pesan.setText(isi);
        jms.send(pesan);

        System.out.println("Mail Berhasil terkirim... ");
    }
}
