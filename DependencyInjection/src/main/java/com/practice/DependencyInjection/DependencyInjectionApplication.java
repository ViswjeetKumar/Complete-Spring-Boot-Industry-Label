package com.practice.DependencyInjection;
import com.practice.DependencyInjection.Devlepment.NotificationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class DependencyInjectionApplication {

	public static void main(String[] args) {
		SpringApplication.run(DependencyInjectionApplication.class, args);
	}

//	➡️This is for using print method. or for managing beens.
//	@Bean
//	CommandLineRunner runner(Devlepment devlepment){
//		return args -> devlepment.printMethod();
//	}

	@Bean
	CommandLineRunner runner(NotificationService service){
		return args -> {
			service.sendBy("whatsapp", "This message is most important from WHATSAPP");
			service.sendBy("email", "Messahe from EMAIL");
			service.sendBy("sms", "Message from SMS");
		};
	}

}
