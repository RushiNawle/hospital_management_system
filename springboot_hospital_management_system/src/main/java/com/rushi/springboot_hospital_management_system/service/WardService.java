package com.rushi.springboot_hospital_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.rushi.springboot_hospital_management_system.dao.WardDao;
import com.rushi.springboot_hospital_management_system.dto.Ward;
import com.rushi.springboot_hospital_management_system.util.ResponseStructure;

@Service
public class WardService {

	@Autowired
	WardDao dao;
	ResponseStructure<Ward> responseStructure = new ResponseStructure<Ward>();

	public ResponseEntity<ResponseStructure<Ward>> addWard(int hospital_id, Ward ward) {
		// TODO Auto-generated method stub
		responseStructure.setMsg("Ward is Added");
		responseStructure.setData(dao.addWard(hospital_id, ward));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Ward>>(responseStructure, HttpStatus.ACCEPTED);
	}

	public ResponseEntity<ResponseStructure<Ward>> updateWard(int ward_id, Ward ward) {
		// TODO Auto-generated method stub
		responseStructure.setMsg("Ward is Updated");
		responseStructure.setData(dao.updateWard(ward_id, ward));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Ward>>(responseStructure, HttpStatus.ACCEPTED);

	}

	public ResponseEntity<ResponseStructure<Ward>> findWardByid(int id) {
		// TODO Auto-generated method stub
		responseStructure.setMsg("Ward is found by given ID ");
		responseStructure.setData(dao.findWardByid(id));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Ward>>(responseStructure, HttpStatus.ACCEPTED);

	}

	public ResponseEntity<ResponseStructure<Ward>> findWardByName(String name) {
		// TODO Auto-generated method stub
		responseStructure.setMsg("Ward is Found by given name");
		responseStructure.setData(dao.findWardByName(name));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Ward>>(responseStructure, HttpStatus.ACCEPTED);
	}
	public ResponseEntity<ResponseStructure<Ward>> deleteWard(int id) {
		// TODO Auto-generated method stub
		responseStructure.setMsg("Ward is deleted");
		responseStructure.setData(dao.deleteWard(id));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Ward>>(responseStructure, HttpStatus.ACCEPTED);
	}
}
