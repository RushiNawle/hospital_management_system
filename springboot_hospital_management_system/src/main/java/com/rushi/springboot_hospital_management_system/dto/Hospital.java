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
public class Hospital {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
	private String hospital_name;
	private String hospital_loc;
	@OneToMany(cascade =CascadeType.ALL)
	@JoinColumn(name = "hospital_id")
	Set<Ward>hospital_wards;
}
