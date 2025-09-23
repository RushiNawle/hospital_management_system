package com.rushi.springboot_hospital_management_system.dto;

import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Ward {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String ward_name;
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "ward_id")
    private Set<Patient>patients;
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name ="ward_id")
	private Set<Doctor>doctors;
}
