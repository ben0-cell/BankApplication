package com.example.BankApplication.service;

import com.example.BankApplication.dto.EmailDetails;
import org.springframework.stereotype.Service;


public interface EmailService {
    void sendEmail(EmailDetails emailDetails);
}
