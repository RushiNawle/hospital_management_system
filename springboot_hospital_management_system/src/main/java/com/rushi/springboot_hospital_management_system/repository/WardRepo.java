package com.rushi.springboot_hospital_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rushi.springboot_hospital_management_system.dto.Ward;

public interface WardRepo extends JpaRepository<Ward, Integer>{

	@Query("SELECT ward FROM Ward ward Where ward.ward_name=:ward_name")
	Ward findWardByName(@Param("ward_name") String name);

}
