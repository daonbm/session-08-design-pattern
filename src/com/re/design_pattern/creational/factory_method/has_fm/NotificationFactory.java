package com.re.design_pattern.creational.factory_method.has_fm;

public class NotificationFactory {

    public Notification createNotification(String channel) {
        if (channel == null || channel.isEmpty())
            return null;

        return switch (channel) {
            case "SMS" -> createSmsNotification();
            case "EMAIL" -> createEmailNotification();
            case "FB" -> createFblNotification();
            case "Zalo" -> createZaloNotification();
            case "LARK" -> createLarkNotification();
            default -> throw new IllegalArgumentException("Unknown channel " + channel);
        };
    }

    private SmsNotification createSmsNotification() {
        return new SmsNotification();
    }

    private EmailNotification createEmailNotification() {
        return new EmailNotification();
    }

    private FbNotification createFblNotification() {
        return new FbNotification();
    }

    private ZaloNotification createZaloNotification() {
        return new ZaloNotification();
    }

    private LarkNotification createLarkNotification() {
        return new LarkNotification();
    }
}
