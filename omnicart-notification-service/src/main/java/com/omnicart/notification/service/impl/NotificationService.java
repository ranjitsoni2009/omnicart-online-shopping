package com.omnicart.notification.service.impl;

import com.omnicart.notification.dto.EmailNotificationRequestDto;
import com.omnicart.notification.dto.NotificationResponseDto;
import com.omnicart.notification.dto.SmsNotificationRequestDto;

public interface NotificationService {

    NotificationResponseDto sendSms(SmsNotificationRequestDto request);
    NotificationResponseDto sendEmail(EmailNotificationRequestDto request);
}
