package com.re.design_pattern.creational.factory_method.none_fm;

public class NotificationService {

    public static void main(String[] args) {
        // EmailNotification teo = new EmailNotification();
        // teo.notifyUser();

        FbNotification teo = new FbNotification();
        teo.notifyUser();
    }
}
