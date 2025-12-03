package com.healthCareDoctorService.service;

import java.util.List;

import com.healthCareDoctorService.model.Doctor;

public interface DoctorServiceCls {
	
	 List<Doctor> getAllDoctors();
	    Doctor getDoctorById(Long id);
	    Doctor saveDoctor(Doctor doctor);

}
