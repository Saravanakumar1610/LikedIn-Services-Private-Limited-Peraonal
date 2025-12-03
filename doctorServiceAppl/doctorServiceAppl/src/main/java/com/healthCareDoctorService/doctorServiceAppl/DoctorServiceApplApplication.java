package com.healthCareDoctorService.doctorServiceAppl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.healthCareDoctorService")
@EntityScan(basePackages = "com.healthCareDoctorService.model")
@EnableJpaRepositories(basePackages ="com.healthCareDoctorService.doctorRepository")
@EnableFeignClients(basePackages = "com.healthCareDoctorService.feignClient")
public class DoctorServiceApplApplication {

	public static void main(String[] args) {
		SpringApplication.run(DoctorServiceApplApplication.class, args);
	}

}
