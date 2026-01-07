package com.practice.DependencyInjection;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component("sms")
public class SMSSendingSystem  implements NotificationSystem{
    public  void sending(String message){
        System.out.println("Sending SMS Message:  "+message);
    }
}
