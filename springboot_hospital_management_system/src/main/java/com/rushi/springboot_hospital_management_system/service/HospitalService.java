package com.rushi.springboot_hospital_management_system.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.rushi.springboot_hospital_management_system.dao.HospitalDao;
import com.rushi.springboot_hospital_management_system.dto.Hospital;
import com.rushi.springboot_hospital_management_system.util.ResponseStructure;

@Service
public class HospitalService {

	ResponseStructure<Hospital> responseStructure=new ResponseStructure<Hospital>();
	@Autowired
	HospitalDao dao;
	public ResponseEntity<ResponseStructure<Hospital>> saveHospital(Hospital hospital) {
		// TODO Auto-generated method stub
		responseStructure.setMsg("Hospital is Saved");
		responseStructure.setData(dao.saveHospital(hospital));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.ACCEPTED);
	}
	public ResponseEntity<ResponseStructure<List<Hospital>>> getHospital() {
		// TODO Auto-generated method stub
		ResponseStructure<List<Hospital>>structure=new ResponseStructure<List<Hospital>>();
		structure.setMsg("Hospital  founds");
		structure.setData(dao.getHospital());
		structure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<List<Hospital>>>(structure,HttpStatus.ACCEPTED);
		
	}
	public ResponseEntity<ResponseStructure<Hospital>> updateHospital(int id, Hospital hospital) {
		// TODO Auto-generated method stub
	    responseStructure.setMsg("Hospital is upadated");
	    responseStructure.setData(dao.updateHospital(id,hospital));
	    responseStructure.setStatus(HttpStatus.ACCEPTED.value());
	    
	    return new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.ACCEPTED);
	   
	}
	public ResponseEntity<ResponseStructure<Hospital>> deleteHospital(int id) {
		// TODO Auto-generated method stub
		
		responseStructure.setMsg("Hospital is Deleted");
		responseStructure.setData(dao.deleteHospital(id));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
	return new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.ACCEPTED);
	}
	public ResponseEntity<ResponseStructure<Hospital>> updateHospitalName(int id, String name) {
		// TODO Auto-generated method stub
		responseStructure.setMsg("Name of the hospital is upadated");
		responseStructure.setData(dao.updateHospitalName(id,name));
		responseStructure.setStatus(HttpStatus.ACCEPTED.value());
		return new ResponseEntity<ResponseStructure<Hospital>>(responseStructure,HttpStatus.ACCEPTED);
		
	}

}
