package com.digthetechnology.dagger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class DaggerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DaggerApplication.class, args);
	}
	
	@GetMapping( value = {"/test1/{name}", "/test2/{name}"})
	public String testName(@PathVariable String name) {
		return name;
	}

}
