package com.rushi.springboot_hospital_management_system.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.rushi.springboot_hospital_management_system.dto.Patient;
import com.rushi.springboot_hospital_management_system.exception.IdNotFoundException;
import com.rushi.springboot_hospital_management_system.exception.NameNotFoundException;
import com.rushi.springboot_hospital_management_system.repository.PatientRepo;
@Repository
public class PatientDao {

	@Autowired
	PatientRepo patientRepo;
	public List<Patient> getAllPatients() {
		// TODO Auto-generated method stub
		return patientRepo.findAll();
	}
	public Patient getPatientByName(String name) {
		// TODO Auto-generated method stub

		 Patient patient=patientRepo.getPatientByName(name);
		  if(patient!=null) {
			  return patient;
		  }
		  else {
			  throw new NameNotFoundException("Name Not found");
		}
	}
	public Patient updatePatientName(int id, String name) {
		// TODO Auto-generated method stub
		Patient dbPatient=patientRepo.findById(id).orElseThrow(()->new IdNotFoundException("Id Not Found Exception "));
        dbPatient.setName(name);		
		return patientRepo.save(dbPatient);
	}
	public Patient updatePatient(int id, Patient patient) {
		// TODO Auto-generated method stub
	Patient dbPatient=patientRepo.findById(id).orElseThrow(()->new IdNotFoundException("Given id is not found"));
	    patient.setAdhar_id(dbPatient.getAdhar_id());
	    patient.setId(dbPatient.getId());
		return patientRepo.save(patient);
	}
	public Patient deletePatient(int id) {
		// TODO Auto-generated method stub
		Patient patient=patientRepo.findById(id).orElseThrow(()->new IdNotFoundException("Given id is not find"));
		patientRepo.delete(patient);
		
		return patient;
		
	}
	
	

}
