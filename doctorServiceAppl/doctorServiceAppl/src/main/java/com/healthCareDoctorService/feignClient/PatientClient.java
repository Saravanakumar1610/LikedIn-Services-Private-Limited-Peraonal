package com.healthCareDoctorService.feignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.healthCareDoctorService.patientDto.PatientDTO;

@FeignClient(name="patient-service",
				   url="http://localhost:8080/api/hkPatientService"
				   )
public interface PatientClient {
	
	 @GetMapping("/{id}")
	    PatientDTO getPatientById(@PathVariable long id);
	}


