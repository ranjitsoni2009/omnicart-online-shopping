package com.omnicart.notification.service.impl;

import com.omnicart.notification.constant.NotificationChannel;
import com.omnicart.notification.constant.NotificationStatus;
import com.omnicart.notification.dto.EmailNotificationRequestDto;
import com.omnicart.notification.dto.NotificationResponseDto;
import com.omnicart.notification.dto.SmsNotificationRequestDto;
import com.omnicart.notification.entity.Notification;
import com.omnicart.notification.provide.EmailNotificationProvider;
import com.omnicart.notification.provide.SmsNotificationProvider;
import com.omnicart.notification.repo.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final SmsNotificationProvider smsProvider;
    private final EmailNotificationProvider emailProvider;
    private final NotificationRepository notificationRepository;

    @Override
    @Transactional
    public NotificationResponseDto sendSms(SmsNotificationRequestDto request) {

        Notification notification = buildNotification(
                request.getReferenceId(),
                request.getPhoneNumber(),
                NotificationChannel.SMS,
                request.getMessage(),
                null
        );

        notification = notificationRepository.save(notification);

        try {
            String providerId = smsProvider.sendSms(
                    request.getPhoneNumber(),
                    request.getMessage()
            );

            notification.setProviderMessageId(providerId);
            notification.setStatus(NotificationStatus.ACCEPTED);
            notification.setSentAt(Instant.now());

            notificationRepository.save(notification);

            return buildResponse(notification, "SMS request accepted by AWS SNS");

        } catch (Exception ex) {

            log.error("SMS notification failed. NotificationId: {}", notification.getId(), ex);

            notification.setStatus(NotificationStatus.FAILED);
            notification.setFailureReason(ex.getMessage());
            notificationRepository.save(notification);
            throw ex;
        }
    }

    @Override
    @Transactional
    public NotificationResponseDto sendEmail(
            EmailNotificationRequestDto request) {

        Notification notification = buildNotification(
                request.getReferenceId(),
                request.getTo(),
                NotificationChannel.EMAIL,
                request.getBody(),
                request.getSubject()
        );

        notification = notificationRepository.save(notification);

        try {
            String providerId = emailProvider.sendEmail(
                    request.getTo(),
                    request.getSubject(),
                    request.getBody(),
                    request.isHtml()
            );

            notification.setProviderMessageId(providerId);
            notification.setStatus(NotificationStatus.ACCEPTED);
            notification.setSentAt(Instant.now());

            notificationRepository.save(notification);

            return buildResponse(
                    notification,
                    "Email request accepted by AWS SES"
            );

        } catch (Exception ex) {

            log.error("Email notification failed. NotificationId: {}",
                    notification.getId(), ex);

            notification.setStatus(NotificationStatus.FAILED);
            notification.setFailureReason(ex.getMessage());

            notificationRepository.save(notification);

            throw ex;
        }
    }

    private Notification buildNotification(
            String referenceId,
            String recipient,
            NotificationChannel channel,
            String message,
            String subject) {

        return Notification.builder()
                .referenceId(referenceId)
                .recipient(recipient)
                .channel(channel)
                .message(message)
                .subject(subject)
                .status(NotificationStatus.PENDING)
                .retryCount(0)
                .build();
    }

    private NotificationResponseDto buildResponse(
            Notification notification,
            String message) {

        return NotificationResponseDto.builder()
                .notificationId(notification.getId())
                .referenceId(notification.getReferenceId())
                .channel(notification.getChannel().name())
                .recipient(notification.getRecipient())
                .providerMessageId(notification.getProviderMessageId())
                .status(notification.getStatus().name())
                .message(message)
                .createdAt(notification.getCreatedAt())
                .build();
    }
}
