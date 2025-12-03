package com.eblishtech.hospitalmgmt.models;

import com.eblishtech.hospitalmgmt.models.Enum.Gender;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class StaffDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String staffName;
	private String staffType;
	
	@Enumerated(EnumType.STRING)
	private Gender gender;
	
	private String email;
}
