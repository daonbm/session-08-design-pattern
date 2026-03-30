package com.re.design_pattern.structural.facade;

public class SmsService {

    public void sendSms(String mobilePhone) {
        System.out.println("Sending an message to " + mobilePhone);
    }
}
