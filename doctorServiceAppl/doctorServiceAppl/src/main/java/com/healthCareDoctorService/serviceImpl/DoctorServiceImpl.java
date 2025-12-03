package com.healthCareDoctorService.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthCareDoctorService.doctorRepository.DoctorRepository;
import com.healthCareDoctorService.feignClient.PatientClient;
import com.healthCareDoctorService.model.Doctor;
import com.healthCareDoctorService.patientDto.PatientDTO;
import com.healthCareDoctorService.service.DoctorServiceCls;
@Service
public class DoctorServiceImpl implements DoctorServiceCls {

	@Autowired
	public DoctorRepository repo;
	
	@Autowired
	private  PatientClient patientClient;
	
	
	
	public DoctorServiceImpl( PatientClient patientClient) {
		

		this.patientClient = patientClient;
	}

	   public PatientDTO fetchPatientDetails(Long patientId) {
	        return patientClient.getPatientById(patientId);
	    }
	@Override
	public List<Doctor> getAllDoctors() {
		return repo	.findAll();
	}

	@Override
	public Doctor getDoctorById(Long id) {
		 return repo.findById(id).orElse(null);
	}

	@Override
	public Doctor saveDoctor(Doctor doctor) {
		return repo.save(doctor);
	}

}
