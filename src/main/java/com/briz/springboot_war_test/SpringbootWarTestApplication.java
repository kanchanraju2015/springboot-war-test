package com.briz.springboot_war_test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringbootWarTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootWarTestApplication.class, args);
	}
	@RequestMapping("/wartest")
	public String test()
	{
		return "<h1>war test</h1>";
		
	}

}
