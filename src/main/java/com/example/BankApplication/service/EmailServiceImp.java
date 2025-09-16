package com.example.BankApplication.service;

import com.example.BankApplication.dto.EmailDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImp implements EmailService {
   @Autowired
   private JavaMailSender mailSender;
   @Value("${spring.mail.username}")
   private String emailSender;
    @Override
    public void sendEmail(EmailDetails emailDetails) {
       try {
           SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
           simpleMailMessage.setFrom(emailSender);
           simpleMailMessage.setTo(emailDetails.getRecipient());
           simpleMailMessage.setSubject(emailDetails.getSubject());
           simpleMailMessage.setText(emailDetails.getMessageBody());
       mailSender.send(simpleMailMessage);
       } catch (MailException e) {
           throw new RuntimeException(e);
       }
    }
}
