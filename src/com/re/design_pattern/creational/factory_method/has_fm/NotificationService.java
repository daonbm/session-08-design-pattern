package com.re.design_pattern.creational.factory_method.has_fm;

public class NotificationService {

    public static void main(String[] args) {
        // Do not use specific method
        // EmailNotification emailNotification = new EmailNotification();
        // emailNotification.notifyUser();

        // Use method through factory method at abstraction by param wanted
        NotificationFactory notificationFactory = new NotificationFactory();
        Notification notification = notificationFactory.createNotification("LARK");
        notification.notifyUser();
    }
}
