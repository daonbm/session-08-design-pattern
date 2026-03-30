package com.re.design_pattern.creational.factory_method.has_fm;

public class SmsNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an SMS notification...");
    }
}
