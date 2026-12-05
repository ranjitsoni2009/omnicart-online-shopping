package com.omnicart.notification.entity;

import com.omnicart.notification.constant.NotificationChannel;
import com.omnicart.notification.constant.TemplateCode;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Entity
@Table(name = "notification_templates")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationTemplate extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "template_code", nullable = false)
    private TemplateCode templateCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "channel", nullable = false)
    private NotificationChannel channel;

    @Column(name = "subject", length = 200)
    private String subject;

    @Lob
    @Column(name = "body", nullable = false)
    private String body;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true;
}
