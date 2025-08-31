package com.example.cervision.controller;

import com.example.cervision.dto.MailSendDto;
import com.example.cervision.service.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/mail")
public class MailController {

    private final MailService mailService;

    @PostMapping("/send")
    public void send(@RequestBody MailSendDto mailSendDto) {
        mailService.send(mailSendDto);
    }
}
