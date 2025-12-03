package com.eblishtech.hospitalmgmt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eblishtech.hospitalmgmt.models.Doctor;
import com.eblishtech.hospitalmgmt.models.MedicalRecord;
import com.eblishtech.hospitalmgmt.models.Patient;
import com.eblishtech.hospitalmgmt.models.StaffDetails;


public interface HospitalMgmtService  {
	
	public List<Patient> get();
	public Patient post(Patient patient);
	public Doctor adddoctorname(Doctor doc);
	public Patient update(Patient patient);
	public void delete(long id);
	public List<StaffDetails> getstaffdetails();
	
	public List<MedicalRecord> getRecords();
	

}
