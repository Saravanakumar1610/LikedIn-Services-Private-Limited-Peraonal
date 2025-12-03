package com.eblishtech.hospitalmgmt.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String doctorname;

	// one doctor may have many patients

	@OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)

	@JsonManagedReference

	private List<Patient> patient;

}
