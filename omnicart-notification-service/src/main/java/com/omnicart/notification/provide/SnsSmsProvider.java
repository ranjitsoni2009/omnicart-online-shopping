package com.omnicart.notification.provide;

import com.omnicart.notification.exception.NotificationException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.MessageAttributeValue;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;
import software.amazon.awssdk.services.sns.model.SnsException;

import java.util.Map;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Component
@RequiredArgsConstructor
public class SnsSmsProvider
        implements SmsNotificationProvider {

    private final SnsClient snsClient;

    @Value("${aws.sns.sms-type:Transactional}")
    private String smsType;

    @Override
    public String sendSms(String phoneNumber, String message) {
        try {
            PublishRequest request = PublishRequest.builder()
                    .phoneNumber(phoneNumber)
                    .message(message)
                    .messageAttributes(
                            Map.of(
                                    "AWS.SNS.SMS.SMSType",
                                    MessageAttributeValue.builder()
                                            .dataType("String")
                                            .stringValue(smsType)
                                            .build()
                            )
                    )
                    .build();

            PublishResponse response =
                    snsClient.publish(request);

            return response.messageId();

        } catch (SnsException ex) {
            throw new NotificationException(
                    "Failed to send SMS via AWS SNS",
                    ex
            );
        }
    }
}
