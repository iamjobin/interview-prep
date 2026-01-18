package com.dd.spring.factory.manual;

public class ProcessClass {

    void emailProcess() {
        Notification notification = NotificationFactory.createNotification("Email");
        notification.notifyLog();
    }

    void smsProcess() {
        Notification notification = NotificationFactory.createNotification("SMS");
        notification.notifyLog();
    }

}
