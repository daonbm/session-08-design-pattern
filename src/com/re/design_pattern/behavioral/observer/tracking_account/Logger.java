package com.re.design_pattern.behavioral.observer.tracking_account;

public class Logger implements Observer {

    @Override
    public void update(User user) {
        System.out.println("Logger: " + user);
    }
}