package com.omnicart.notification.entity;

import com.omnicart.notification.constant.NotificationChannel;
import com.omnicart.notification.constant.NotificationStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

/**
 * Created by Ranjit Soni on 05-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Entity
@Table(name = "notifications")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Notification extends BaseEntity {

    // Kafka event ID or unique request ID
    @Column(name = "event_id")
    private String eventId;

    // Prevents duplicate processing
    @Column(name = "idempotency_key", unique = true)
    private String idempotencyKey;

    // Order ID, Payment ID, User ID etc.
    @Column(name = "reference_id")
    private String referenceId;

    @Column(name = "recipient", nullable = false)
    private String recipient;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationChannel channel;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationStatus status;

    // Optional relationship to reusable template
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id")
    private NotificationTemplate template;

    // Snapshot of actual content sent
    @Column(length = 200)
    private String subject;

    @Lob
    @Column(nullable = false)
    private String message;

    // AWS SNS Message ID / SES Message ID
    @Column(name = "provider_message_id")
    private String providerMessageId;

    @Column(name = "failure_reason", length = 1000)
    private String failureReason;

    @Builder.Default
    @Column(name = "retry_count", nullable = false)
    private Integer retryCount = 0;

    @Column(name = "sent_at", nullable = false)
    private Instant sentAt;

    @Column(name = "delivered_at", nullable = false)
    private Instant deliveredAt;
}
