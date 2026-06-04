package com.example.libms_email.service;

import com.example.libms_email.dto.EmailRequestDto;
import com.example.libms_email.properties.MailProperties;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);
    private final JavaMailSender mailSender;
    private final MailProperties mailProperties;

    public void sendEmail(EmailRequestDto request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(mailProperties.getFrom());
        message.setTo(request.getEmail());
        message.setSubject("Library Management System");
        message.setText(request.getMessage());
        mailSender.send(message);
        log.info("Email sent to {}", request.getEmail());
    }
}

