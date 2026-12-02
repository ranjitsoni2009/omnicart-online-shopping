package com.omnicart.notification.provide;

import com.omnicart.notification.exception.NotificationException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sesv2.SesV2Client;
import software.amazon.awssdk.services.sesv2.model.*;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Component
@RequiredArgsConstructor
public class SesEmailProvider
        implements EmailNotificationProvider {

    private final SesV2Client sesClient;

    @Value("${aws.ses.sender-email}")
    private String senderEmail;

    @Override
    public String sendEmail(String to, String subject, String body, boolean html) {

        try {
            Content subjectContent = Content.builder()
                    .data(subject)
                    .build();

            Body emailBody = null;

            if (html) {
                emailBody = Body.builder()
                        .html(Content.builder()
                                .data(body)
                                .build())
                        .build();
            } else {
                emailBody = Body.builder()
                        .text(Content.builder()
                                .data(body)
                                .build())
                        .build();
            }

            Destination destination =
                    Destination.builder().toAddresses(to).build();

            Message message = Message.builder()
                    .subject(subjectContent)
                    .body(emailBody)
                    .build();

            SendEmailRequest request =
                    SendEmailRequest.builder()
                            .fromEmailAddress(senderEmail)
                            .destination(destination)
                            .content(EmailContent.builder().simple(message).build())
                            .build();

            SendEmailResponse response = sesClient.sendEmail(request);
            return response.messageId();

        } catch (SesV2Exception ex) {
            throw new NotificationException("Failed to send Email via AWS SES", ex);
        }
    }
}
