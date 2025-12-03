package com.healthCareDoctorService.doctorRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthCareDoctorService.model.Doctor;
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

}
