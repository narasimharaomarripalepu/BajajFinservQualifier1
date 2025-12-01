package com.bajajfinservtest.qualifier1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.bajajfinservtest.qualifier1.Service.WebHookService;

@SpringBootApplication
public class Qualifier1Application {

	private static WebHookService webHookService;

	public Qualifier1Application(WebHookService webHookService){
		this.webHookService=webHookService;
	}
	public static void main(String[] args) {
		SpringApplication.run(Qualifier1Application.class, args);
	}

	@Bean
	public CommandLineRunner executeOnStartup(){
		return args ->{
			System.out.println("started");
			webHookService.sendWebHook();};
	}

}
