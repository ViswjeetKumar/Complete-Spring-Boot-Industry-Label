package com.practice.DependencyInjection;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("email")
//@Primary
public class EmelSendingSystem implements NotificationSystem {
public  void sending(String message){
    System.out.println("Sending Email Message:  "+message);
}
}
