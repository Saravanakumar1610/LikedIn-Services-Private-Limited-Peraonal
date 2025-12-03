package com.eblishtech.hospitalmgmt.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eblishtech.hospitalmgmt.models.Doctor;
import com.eblishtech.hospitalmgmt.models.MedicalRecord;
import com.eblishtech.hospitalmgmt.models.Patient;
import com.eblishtech.hospitalmgmt.models.StaffDetails;
import com.eblishtech.hospitalmgmt.repository.Doctorrepository;
import com.eblishtech.hospitalmgmt.repository.MedicalRecordrepository;
import com.eblishtech.hospitalmgmt.repository.Patientrepository;
import com.eblishtech.hospitalmgmt.repository.StaffDetailsRepository;

import com.eblishtech.hospitalmgmt.service.HospitalMgmtService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

@Service
public class HospitalMgmtServiceImpl implements HospitalMgmtService {

	@Autowired
	private Patientrepository patientrepository;

	@Autowired
	private StaffDetailsRepository staffdetailsrepository;

	@Autowired
	private Doctorrepository doctorrepository;
	@Autowired
	private MedicalRecordrepository recordrepository;

	public HospitalMgmtServiceImpl(Patientrepository patientrepository, StaffDetailsRepository staffdetailsrepository,
			Doctorrepository doctorrepository,MedicalRecordrepository recordrepository) {

		this.patientrepository = patientrepository;
		this.staffdetailsrepository = staffdetailsrepository;
		this.doctorrepository = doctorrepository;
		this.recordrepository=recordrepository;
	}

	@Autowired
	private EntityManager entitymanager;

	@Override
	public List<Patient> get() {

		Query query = entitymanager.createNamedQuery("Patient.findByPatientType");
		return query.getResultList();
	}

	@Override
	public Patient post(Patient patient) {

		
//		  Doctor doctor =
//		  doctorrepository.findById(patient.getDoctor().getId()).orElseThrow(() -> new RuntimeException("Doctor not found")); 
		//  patient.setDoctor(doctor);
		  
		  return patientrepository.save(patient);
		 



	}

	@Override
	public Patient update(Patient patient) {
		patientrepository.save(patient);
		return patient;

	}

	@Override
	public void delete(long id) {
		patientrepository.deleteById(id);

	}

	@Override
	public Doctor adddoctorname(Doctor doc) {
		doctorrepository.save(doc);

		return doc;
	}

	@Override
	public List<StaffDetails> getstaffdetails() {
		return staffdetailsrepository.findAll();

	}

	@Override
	public List<MedicalRecord> getRecords() {
		
		return recordrepository.findAll();
	}

}
