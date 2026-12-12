package com.example.exampledemo;

import com.example.exampledemo.service.BankService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:beans.xml")
public class ExampleDemoApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context =
				SpringApplication.run(ExampleDemoApplication.class, args);

		BankService service = context.getBean("bankService", BankService.class);

		service.show();
	}
}