package com.eblishtech.hospitalmgmt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.eblishtech.hospitalmgmt.models.Patient;
import com.eblishtech.hospitalmgmt.models.Enum.PatientType;



public interface Patientrepository extends JpaRepository<Patient, Long> {
	/*
	 * @Query(nativeQuery = true,value=
	 * "select patient.firstname,patient.gender,patient.patient_type,doctor.doctorname,doctor.id AS doctor_id from patient join doctor on patient.doctor_id = doctor.id where patient.patient_type=:patientType"
	 * ) List<Patient> findByPatientType(@Param("patientType") String patientType );
	 * 
	 */
	  
//	 SELECT p.first_name, p.last_name, p.contact_number, p.email, d.id AS doctor_id, d.doctorname AS doctorname FROM patient p JOIN doctor d ON p.doctor_id = d.id where p.patient_Type=:patientType")
// "SELECT * from patient p
//	 select patient.firstname,patient.gender,patient.patient_type,doctor.doctorname from patient left join doctor on patient.doctor_id = doctor.id
}
