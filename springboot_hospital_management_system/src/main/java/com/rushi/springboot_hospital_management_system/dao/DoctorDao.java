package com.rushi.springboot_hospital_management_system.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.rushi.springboot_hospital_management_system.dto.Doctor;
import com.rushi.springboot_hospital_management_system.exception.IdNotFoundException;
import com.rushi.springboot_hospital_management_system.exception.NameNotFoundException;
import com.rushi.springboot_hospital_management_system.repository.DoctorRepo;

@Repository
public class DoctorDao {

	@Autowired
	DoctorRepo doctorRepo;

	public List<Doctor> getAllDoctors() {
		// TODO Auto-generated method stub
		return doctorRepo.findAll();
	}

	public Doctor getDoctorById(int id) {
		// TODO Auto-generated method stub
		return doctorRepo.findById(id).orElseThrow(() -> new IdNotFoundException("Given id is not found"));
	}

	public List<Doctor> getDoctorsByWard(String ward_name) {
		// TODO Auto-generated method stub
		List<Doctor> doctors = doctorRepo.getDoctorsByWard(ward_name);
		if (doctors.isEmpty()) {
			throw new NameNotFoundException("Given name of the ward is not found");
		} else {
			return doctors;
		}
	}

	public Doctor updateDoctorName(String name, int id) {
		// TODO Auto-generated method stub
		Doctor doctor=doctorRepo.findById(id).orElseThrow(()->new IdNotFoundException("Given Id is not found"));
		doctor.setName(name);
		return doctorRepo.save(doctor);
	}

	public Doctor updateDoctor(int id, Doctor doctor) {
		// TODO Auto-generated method stub
		
		Doctor dbDoctor=doctorRepo.findById(id).orElseThrow(()-> new IdNotFoundException("Given id is not found"));
		doctor.setId(dbDoctor.getId());
		doctor.setDr_id(dbDoctor.getDr_id());
		
		return doctorRepo.save(doctor);
	}

	public Doctor deleteDoctor(int id) {
		// TODO Auto-generated method stub
		Doctor doctor=doctorRepo.findById(id).orElseThrow(()-> new IdNotFoundException("Given id is not found"));
		doctorRepo.delete(doctor);;
		return doctor;
	}
	
	

}
