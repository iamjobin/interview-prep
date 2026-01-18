package com.dd.spring.factory.manual;

public class NotificationFactory {

    public static final String TYPE_EMAIL = "Email";

    public static final String TYPE_SMS = "SMS";

    public static Notification createNotification(String type) {
        if (TYPE_EMAIL.equals(type)) {
            return new EmailNotification();
        } else if (TYPE_SMS.equals(type)) {
            return new SMSNotification();
        } else {
            throw new IllegalArgumentException("Unknown Type");
        }
    }

}
