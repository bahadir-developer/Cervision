package com.example.cervision.service;

import com.example.cervision.dto.MailSendDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class MailService {

    private final JavaMailSender javaMailSender;

    public void send(MailSendDto mailSendDto){
        log.info("Mail - Send Started...");

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("cervision.edu.az@gmail.com");
        message.setSubject("New Message - Offer");
        message.setText(mailSendDto.getMessage());
        javaMailSender.send(message);

        log.info("Mail - Send Ended");
    }
}
