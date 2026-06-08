package com.example.libms_email.service.contracts;

import com.example.libms_email.dto.EmailRequestDto;

public interface IEmailService {
    void sendEmail(EmailRequestDto request);
}
