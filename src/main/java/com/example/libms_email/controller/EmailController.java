package com.example.libms_email.controller;


import com.example.libms_email.dto.EmailRequestDto;
import com.example.libms_email.service.EmailServiceImpl;
import com.example.libms_email.service.contracts.IEmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
@RequiredArgsConstructor
public class EmailController {

    private final IEmailService emailService;

    @PostMapping("/send-email")
    public ResponseEntity<Void> sendEmail(@Valid @RequestBody EmailRequestDto request) {
        emailService.sendEmail(request);
        return ResponseEntity.ok().build();
    }
}