package com.omnicart.notification.service.impl;

import com.omnicart.notification.constant.NotificationStatus;
import com.omnicart.notification.dto.EmailNotificationRequestDto;
import com.omnicart.notification.dto.NotificationResponseDto;
import com.omnicart.notification.dto.SmsNotificationRequestDto;
import com.omnicart.notification.provide.EmailNotificationProvider;
import com.omnicart.notification.provide.SmsNotificationProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final SmsNotificationProvider smsProvider;
    private final EmailNotificationProvider emailProvider;

    @Override
    public NotificationResponseDto sendSms(SmsNotificationRequestDto request) {

        String providerId = smsProvider.sendSms(request.getPhoneNumber(), request.getMessage());

        return NotificationResponseDto.builder()
                .notificationId(UUID.randomUUID().toString())
                .referenceId(request.getReferenceId())
                .channel("SMS")
                .recipient(request.getPhoneNumber())
                .providerMessageId(providerId)
                .status(NotificationStatus.ACCEPTED.name())
                .message("SMS request accepted by AWS SNS")
                .createdAt(Instant.now())
                .build();
    }

    @Override
    public NotificationResponseDto sendEmail(EmailNotificationRequestDto request) {

        String providerId = emailProvider.sendEmail(
                request.getTo(),
                request.getSubject(),
                request.getBody(),
                request.isHtml()
        );

        return NotificationResponseDto.builder()
                .notificationId(UUID.randomUUID().toString())
                .referenceId(request.getReferenceId())
                .channel("EMAIL")
                .recipient(request.getTo())
                .providerMessageId(providerId)
                .status(NotificationStatus.ACCEPTED.name())
                .message("Email request accepted by AWS SES")
                .createdAt(Instant.now())
                .build();
    }
}
