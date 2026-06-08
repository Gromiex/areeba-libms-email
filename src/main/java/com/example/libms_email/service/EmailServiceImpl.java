package com.example.libms_email.service;

import com.example.libms_email.dto.EmailRequestDto;
import com.example.libms_email.mapper.EmailLogMapper;
import com.example.libms_email.model.EmailLog;
import com.example.libms_email.properties.MailProperties;
import com.example.libms_email.repositories.EmailLogRepository;
import com.example.libms_email.service.contracts.IEmailService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements IEmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);
    private final JavaMailSender mailSender;
    private final MailProperties mailProperties;
    private final EmailLogMapper mapper;
    private final EmailLogRepository repository;
    private static final String EMAIL_SUBJECT = "Library Management System";

    @Override
    @Transactional
    public void sendEmail(EmailRequestDto request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(mailProperties.getFrom());
        message.setTo(request.getToEmail());
        message.setSubject(EMAIL_SUBJECT);
        message.setText(request.getMessage());
        mailSender.send(message);

        EmailLog emailLog = mapper.toEntity(request);
        emailLog.setFromEmail(mailProperties.getFrom());
        emailLog.setSubject(EMAIL_SUBJECT);

        repository.save(emailLog);
        log.info("Email sent to {}", request.getToEmail());
    }

}

