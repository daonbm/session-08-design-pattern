package com.re.design_pattern.creational.factory_method.has_fm;

public class FbNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending a facebook notification...");
    }
}
