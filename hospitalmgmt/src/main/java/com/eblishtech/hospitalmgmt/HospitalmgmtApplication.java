package com.eblishtech.hospitalmgmt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.eblishtech.hospitalmgmt")
@EnableJpaRepositories(basePackages = "com.eblishtech.hospitalmgmt.repository")
@EntityScan(basePackages = "com.eblishtech.hospitalmgmt.models")
public class HospitalmgmtApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalmgmtApplication.class, args);
	}

}