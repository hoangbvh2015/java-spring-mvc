package com.sowhat.shopacc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.boot.security.autoconfigure.web.servlet.SecurityFilterAutoConfiguration;
// import org.springframework.boot.security.autoconfigure.web.servlet.ServletWebSecurityAutoConfiguration;
import org.springframework.context.ApplicationContext;

// @SpringBootApplication(exclude = {
// 		ServletWebSecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class })
@SpringBootApplication()
public class ShopaccApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopaccApplication.class, args);
		ApplicationContext abc = SpringApplication.run(ShopaccApplication.class, args);
		for (String s : abc.getBeanDefinitionNames()) {
			System.out.println(s);
		}

	}

}
