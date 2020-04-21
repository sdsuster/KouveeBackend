package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.email_verification.EmailVerification;
import com.example.Kouvee.services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    public JavaMailSender emailSender;


    @Override
    public void sendEmailVerification(EmailVerification emailVerification) {
        MimeMessage mimeMessage = emailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");


        String htmlMsg = "<h3>Verifikasi Email</h3>" +
                "\n<a href=\""+"http://localhost:8081/verify/"+emailVerification.getToken()+"\"> Klik Disini</a>"+
                " uatau"+
                "\n<a href=\""+"https://kouveep3l-k1.firebaseapp.com/verify/"+emailVerification.getToken()+"\"> Klik Disini</a>"+
                "\n atau masukan:"+
                "<b>"+emailVerification.getToken()+"</b>";

        try {
            helper.setTo(emailVerification.getEmail());
            helper.setText(htmlMsg, true);
            helper.setSubject("Email Verifikasi Kouvee Pet Shop");
        }catch (Exception ignored){

        }

        emailSender.send(mimeMessage);
    }
}