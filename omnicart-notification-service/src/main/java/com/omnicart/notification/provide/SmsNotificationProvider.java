package com.omnicart.notification.provide;

public interface SmsNotificationProvider {
    String sendSms(String phoneNumber, String message);
}
