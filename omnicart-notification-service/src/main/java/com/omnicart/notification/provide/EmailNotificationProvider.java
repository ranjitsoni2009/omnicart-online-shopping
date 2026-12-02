package com.omnicart.notification.provide;

public interface EmailNotificationProvider {
    String sendEmail(String to, String subject, String body, boolean html);
}
