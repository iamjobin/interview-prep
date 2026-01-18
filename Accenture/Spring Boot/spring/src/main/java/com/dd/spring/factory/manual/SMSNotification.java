package com.dd.spring.factory.manual;

public class SMSNotification implements Notification {

    @Override
    public void notifyLog() {
        System.out.println("SMS was sent.");
    }

}
