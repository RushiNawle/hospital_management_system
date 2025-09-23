package com.rushi.springboot_hospital_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.rushi.springboot_hospital_management_system.dao.DoctorDao;
import com.rushi.springboot_hospital_management_system.dto.Doctor;
import com.rushi.springboot_hospital_management_system.util.ResponseStructure;

@Service
public class DoctorService {

	@Autowired
	DoctorDao dao;

	ResponseStructure<Doctor> structure = new ResponseStructure<Doctor>();

	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctors() {
		// TODO Auto-generated method stub

		ResponseStructure<List<Doctor>> responseStructure = new ResponseStructure<List<Doctor>>();

		responseStructure.setMsg("All Doctors Fetch");
		responseStructure.setData(dao.getAllDoctors());
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(responseStructure, HttpStatus.ACCEPTED);
	}

	public ResponseEntity<ResponseStructure<Doctor>> getDoctorById(int id) {
		// TODO Auto-generated method stub
		structure.setMsg("Doctor is Fetch");
		structure.setData(dao.getDoctorById(id));
		structure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Doctor>>(structure, HttpStatus.ACCEPTED);

	}

	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByWard(String ward_name) {
		// TODO Auto-generated method stub
		ResponseStructure<List<Doctor>> responseStructure = new ResponseStructure<List<Doctor>>();

		responseStructure.setMsg("Doctor's are Fetch By ward");
		responseStructure.setData(dao.getDoctorsByWard(ward_name));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(responseStructure, HttpStatus.ACCEPTED);

	}

	public ResponseEntity<ResponseStructure<Doctor>> updateDoctorName(String name, int id) {
		// TODO Auto-generated method stub
		structure.setMsg("Doctor is Updated");
		structure.setData(dao.updateDoctorName(name, id));
		structure.setStatus(HttpStatus.ACCEPTED.value());

		return new ResponseEntity<ResponseStructure<Doctor>>(structure, HttpStatus.ACCEPTED);
	}

	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(int id, Doctor doctor) {
		// TODO Auto-generated method stub
		structure.setMsg("Doctor is updated");
		structure.setData(dao.updateDoctor(id, doctor));
		structure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Doctor>>(structure, HttpStatus.ACCEPTED);
	}

	public ResponseEntity<ResponseStructure<Doctor>> deleteDoctor(int id) {
		// TODO Auto-generated method stub
		structure.setMsg("Doctor is deleted");
		structure.setData(dao.deleteDoctor(id));
		structure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Doctor>>(structure, HttpStatus.ACCEPTED);

	}

}
