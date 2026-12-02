package com.omnicart.notification.exception;

import software.amazon.awssdk.services.sns.model.SnsException;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
public class NotificationException extends RuntimeException {

    public NotificationException(String message) {
        super(message);
    }

    public NotificationException(String message, Throwable cause) {
        super(message, cause);
    }
}
