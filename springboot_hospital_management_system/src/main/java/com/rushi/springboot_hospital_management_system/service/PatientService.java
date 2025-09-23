package com.rushi.springboot_hospital_management_system.service;

import java.sql.Struct;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.rushi.springboot_hospital_management_system.dao.PatientDao;
import com.rushi.springboot_hospital_management_system.dto.Patient;
import com.rushi.springboot_hospital_management_system.util.ResponseStructure;

@Service
public class PatientService {

	@Autowired
	PatientDao dao;
	ResponseStructure<List<Patient>> responseStructure = new ResponseStructure<List<Patient>>();
	ResponseStructure<Patient> structure = new ResponseStructure<Patient>();

	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatients() {
		// TODO Auto-generated method stub
		responseStructure.setMsg("Patients are fetch");
		responseStructure.setData(dao.getAllPatients());
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<List<Patient>>>(responseStructure, HttpStatus.ACCEPTED);
	}

	public ResponseEntity<ResponseStructure<Patient>> getPatientByName(String name) {
		// TODO Auto-generated method stub
		
		structure.setMsg("Patient is Fetch");
		structure.setData(dao.getPatientByName(name));
		structure.setStatus(HttpStatus.ACCEPTED.value());

		return new ResponseEntity<ResponseStructure<Patient>>(structure, HttpStatus.ACCEPTED);
	}

	public ResponseEntity<ResponseStructure<Patient>> updatePatientName(int id, String name) {
		// TODO Auto-generated method stub
	 structure.setMsg("Patient is updated");
	 structure.setData(dao.updatePatientName(id,name));
	 structure.setStatus(HttpStatus.ACCEPTED.value());
	 return new ResponseEntity<ResponseStructure<Patient>>(structure,HttpStatus.ACCEPTED);
	}

	public ResponseEntity<ResponseStructure<Patient>> updatePatient(int id, Patient patient) {
		// TODO Auto-generated method stub
		structure.setMsg("Patient is updated");
		structure.setData(dao.updatePatient(id,patient));
		structure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Patient>>(structure,HttpStatus.ACCEPTED);
	}

	public ResponseEntity<ResponseStructure<Patient>> deletePatient(int id) {
		// TODO Auto-generated method stub
		structure.setMsg("Patient is deleted");
		structure.setData(dao.deletePatient(id));
		structure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Patient>>(structure,HttpStatus.ACCEPTED);
	}
}
