package com.rushi.springboot_hospital_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rushi.springboot_hospital_management_system.dto.Patient;

public interface PatientRepo extends JpaRepository<Patient, Integer> {

	@Query("SELECT patient FROM Patient patient where patient.name=:name")
	Patient getPatientByName(@Param("name")String name);

}
