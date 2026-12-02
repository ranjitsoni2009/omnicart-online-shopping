package com.omnicart.notification.controller;

import com.omnicart.notification.dto.EmailNotificationRequestDto;
import com.omnicart.notification.dto.NotificationResponseDto;
import com.omnicart.notification.dto.SmsNotificationRequestDto;
import com.omnicart.notification.service.impl.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/sms")
    public ResponseEntity<NotificationResponseDto> sendSms(
            @Valid @RequestBody SmsNotificationRequestDto request) {
        return ResponseEntity.accepted().body(notificationService.sendSms(request));
    }

    @PostMapping("/email")
    public ResponseEntity<NotificationResponseDto> sendEmail(
            @Valid @RequestBody EmailNotificationRequestDto request) {
        return ResponseEntity.accepted().body(notificationService.sendEmail(request));
    }
}
