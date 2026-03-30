package com.re.design_pattern.creational.factory_method.has_fm;

public class LarkNotification implements Notification{
    @Override
    public void notifyUser() {
        System.out.println("Sending message by Lark...");
    }
}
