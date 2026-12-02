package com.omnicart.notification.dto;

import lombok.*;

import java.time.Instant;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationResponseDto {

    private String notificationId;
    private String referenceId;
    private String channel;
    private String recipient;
    private String providerMessageId;
    private String status;
    private String message;
    private Instant createdAt;
}
