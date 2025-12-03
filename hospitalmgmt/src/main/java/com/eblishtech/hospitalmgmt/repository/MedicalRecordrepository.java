package com.eblishtech.hospitalmgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eblishtech.hospitalmgmt.models.MedicalRecord;

public interface MedicalRecordrepository extends JpaRepository<MedicalRecord,Long> {

}
