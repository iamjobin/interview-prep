package com.dd.spring.factory.manual;

public class EmailNotification implements Notification {

    @Override
    public void notifyLog() {
        System.out.println("EMail was sent.");
    }

}
