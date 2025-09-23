package com.rushi.springboot_hospital_management_system.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.rushi.springboot_hospital_management_system.dto.Doctor;
import com.rushi.springboot_hospital_management_system.dto.Hospital;
import com.rushi.springboot_hospital_management_system.dto.Patient;
import com.rushi.springboot_hospital_management_system.dto.Ward;
import com.rushi.springboot_hospital_management_system.exception.IdNotFoundException;
import com.rushi.springboot_hospital_management_system.repository.HospitalRepo;
import com.rushi.springboot_hospital_management_system.repository.WardRepo;

@Repository
public class WardDao {

	@Autowired
	WardRepo repo;
	@Autowired
	HospitalRepo hospitalRepo;

	public Ward addWard(int hospital_id, Ward ward) {
		// TODO Auto-generated method stub
		Hospital dbHospital = hospitalRepo.findById(hospital_id)
				.orElseThrow(() -> new IdNotFoundException("Given id is not found"));
		dbHospital.getHospital_wards().add(ward);
		hospitalRepo.save(dbHospital);
		return ward;
	}

	public Ward updateWard(int ward_id, Ward ward) {
		// TODO Auto-generated method stub
		Ward dbWard = repo.findById(ward_id).orElseThrow(() -> new IdNotFoundException("given id not found"));
		ward.setId(dbWard.getId());

		for (Doctor doctor : dbWard.getDoctors()) {

			ward.getDoctors().add(doctor);
		}
		for (Patient patient : dbWard.getPatients()) {

			ward.getPatients().add(patient);
		}
		return repo.save(ward);

	}

	public Ward findWardByid(int id) {
		// TODO Auto-generated method stub

		return repo.findById(id).orElseThrow(() -> new IdNotFoundException("Given ID is not found"));
	}

	public Ward findWardByName(String name) {
		// TODO Auto-generated method stub
		return repo.findWardByName(name);
	}

	public Ward deleteWard(int id) {
		// TODO Auto-generated method stub
		Ward ward = repo.findById(id).orElseThrow(() -> new IdNotFoundException("Given id is not found"));
		repo.delete(ward);
		return ward;
	}
}
