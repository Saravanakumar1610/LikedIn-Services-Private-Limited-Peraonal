package com.eblishtech.hospitalmgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eblishtech.hospitalmgmt.models.Doctor;

public interface Doctorrepository extends JpaRepository<Doctor, Long> {

	Doctor findByDoctorname(String doctorname);

}
