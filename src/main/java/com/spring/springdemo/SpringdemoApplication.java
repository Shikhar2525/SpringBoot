package com.spring.springdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.spring.springdemo.dao.UserRepository;
import com.spring.springdemo.entities.User;

@SpringBootApplication
public class SpringdemoApplication {

	public static void main(String[] args) {
		ApplicationContext context= SpringApplication.run(SpringdemoApplication.class, args);
		UserRepository userRepository = context.getBean(UserRepository.class);

		//Create user
		User user = new User();
		user.setName("John Doe");
		user.setCity("Indore");
		user.setStatus("Hello world");
		User savedUser= userRepository.save(user);
		savedUser.toString();

	}

}
