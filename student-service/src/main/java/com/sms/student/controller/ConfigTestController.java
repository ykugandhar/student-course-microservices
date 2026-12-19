package com.sms.student.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RefreshScope
@RestController
public class ConfigTestController {

    @Value("${student.service.message}")
    private String message;

    @GetMapping("/config/message")
    public String getMessage() {
        return message;
    }
}