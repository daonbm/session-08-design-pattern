package com.re.design_pattern.creational.factory_method.none_fm;

public class NotificationApp {

    public static void main(String[] args) {
//        EmailNotification emailNotification = new EmailNotification();
//        emailNotification.notifyUser();

        FbNotification fbNotification = new FbNotification();
        fbNotification.notifyUser();
    }
}
