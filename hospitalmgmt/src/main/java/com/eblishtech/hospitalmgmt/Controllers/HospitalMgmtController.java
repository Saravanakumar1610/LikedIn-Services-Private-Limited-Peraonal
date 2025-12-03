package com.eblishtech.hospitalmgmt.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eblishtech.hospitalmgmt.models.Doctor;
import com.eblishtech.hospitalmgmt.models.MedicalRecord;
import com.eblishtech.hospitalmgmt.models.Patient;
import com.eblishtech.hospitalmgmt.models.StaffDetails;
import com.eblishtech.hospitalmgmt.serviceimpl.HospitalMgmtServiceImpl;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/hospital")
public class HospitalMgmtController  {
	
	@Autowired
	private HospitalMgmtServiceImpl serviceImpl;
	
	@GetMapping("/patientDetails")
	public List<Patient> getMethodName() {
		return serviceImpl.get();
	}
	@GetMapping("/staffdetails")
	public List<StaffDetails> getstaffdetails() {		
		return serviceImpl.getstaffdetails();
	}
	@GetMapping("/medicalrecord")
	public List<MedicalRecord> getRecordMethodName() {
		return serviceImpl.getRecords();
	}
	
	
	@PostMapping("/save")
	public Patient postMethodName(@RequestBody Patient patient) {
	
		serviceImpl.post(patient);
		
		return patient;
	}
	@PostMapping("/adddoctorname")
	public Doctor postMethodName(@RequestBody Doctor doc) {
		return serviceImpl.adddoctorname(doc);
	}
	
	@PutMapping("/update")
	public Patient putMethodName( @RequestBody Patient patient) {
	return	serviceImpl.update(patient);		
	
	}	
	  @DeleteMapping("/delete/{id}")
	  public String delete(@PathVariable long id) {
	  serviceImpl.delete(id);
	  return "deleted Successfully"; 
	  }
	 
}

/*
 * 
 * {
   
    
    "firstName":"rajesh",
    "lastName":"kanthasamy",
    "gender":"MALE",
    "patientType":"INPATIENT",
    "contactNumber":"9500744192",
    "email":"rajesh@gmail.com",    
    "doctor":{
        "id":1
    }*/


/*
 * @PostMapping("/save") public Patient postMethodName(@RequestBody Patient
 * patient, Doctor doc) {
 * 
 * doc=patient.getDoctor(); if(doc!=null) { Doctor db
 * =serviceImpl.findDoctorByName(doc.getDoctorname()); if (db!=null) {
 * patient.setDoctor(db); } else { Exception e; } } return
 * serviceImpl.post(patient, doc);
 * 
 * // return patient;
 */