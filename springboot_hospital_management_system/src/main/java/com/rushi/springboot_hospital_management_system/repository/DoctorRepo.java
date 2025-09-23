package com.rushi.springboot_hospital_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rushi.springboot_hospital_management_system.dto.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor, Integer> {

	@Query("SELECT doctors From Ward ward WHERE ward.ward_name=:ward_name")
	List<Doctor> getDoctorsByWard(@Param("ward_name") String ward_name);

}
