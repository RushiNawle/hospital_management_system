package com.rushi.springboot_hospital_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rushi.springboot_hospital_management_system.dto.Hospital;

public interface HospitalRepo extends JpaRepository<Hospital, Integer>{

}
