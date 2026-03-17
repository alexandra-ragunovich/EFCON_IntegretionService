package com.integretion_service.integretion_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;


@SpringBootApplication()
public class IntegretionServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(IntegretionServiceApplication.class, args);
	}

}
