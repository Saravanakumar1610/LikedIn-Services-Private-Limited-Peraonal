package com.healthCareDoctorService.doctorResource;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthCareDoctorService.model.Doctor;
import com.healthCareDoctorService.patientDto.PatientDTO;
import com.healthCareDoctorService.serviceImpl.DoctorServiceImpl;

@RestController
@RequestMapping("/api/doctorAppl")

public class DoctorResourcesControl {

	@Autowired
	public DoctorServiceImpl impl;

	public DoctorResourcesControl(DoctorServiceImpl impl) {
		this.impl = impl;

	}

	@GetMapping("/patients/{id}")
    public PatientDTO getPatientInfo(@PathVariable("id") long id) {
        return impl.fetchPatientDetails(id);
    }

	@GetMapping("/get")
	public List<Doctor> getAllDoctorDetails() {
		return impl.getAllDoctors();
	}

	@PostMapping("/post")
	public Doctor postDoctorDetails(@RequestBody Doctor doctor) {
		return impl.saveDoctor(doctor);
	}
	}
