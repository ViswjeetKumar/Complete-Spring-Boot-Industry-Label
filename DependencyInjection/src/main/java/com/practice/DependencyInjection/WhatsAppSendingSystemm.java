package com.practice.DependencyInjection;

import org.springframework.stereotype.Component;

@Component("whatsapp")
public class WhatsAppSendingSystemm implements NotificationSystem{
    @Override
    public void sending(String message) {
        System.out.println("Message from whatsApp"+message);
    }
}
