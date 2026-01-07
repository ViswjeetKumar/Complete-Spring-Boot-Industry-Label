package com.practice.DependencyInjection;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class Devlepment {
    // '✔️This is field injection
//@Autowired
//@Qualifier("emelSendingSystem")
//    private NotificationSystem notificationSystem;

//    ✔️This is Setter injection
//    private NotificationSystem notificationSystem;
//    @Autowired
//    public void setNotification(@Qualifier("emailSystem") NotificationSystem notificationSystem){
//        this.notificationSystem=notificationSystem;
//    }

//✔️This is Constructor Injection
//    private final NotificationSystem notificationSystem;
//    public Devlepment (@Qualifier("emelSendingSystem") NotificationSystem notificationSystem){
//        this.notificationSystem=notificationSystem;
//    }

//@Autowired
//    Map<String, NotificationSystem> notificationSystemMap;
//
//    public void printMethod(){
////    notificationSystem.sending("Doing greate...");
//        for(var notificationSystem:notificationSystemMap.entrySet()){
//            System.out.println(notificationSystem.getKey());
//            notificationSystem.getValue().sending("Importent message for this Company.");
//        }
//}
@Component
public  class NotificationService{
    @Autowired
    Map<String, NotificationSystem> notificationSystemMap = new HashMap<>();
    public void sendBy(String type, String message){
        NotificationSystem system = notificationSystemMap.get(type.toLowerCase());
        if(system==null){
            throw new IllegalArgumentException(
                    "Unsupported Execption type"+ type
            );
        }
        system.sending(message);

    }
}
}
