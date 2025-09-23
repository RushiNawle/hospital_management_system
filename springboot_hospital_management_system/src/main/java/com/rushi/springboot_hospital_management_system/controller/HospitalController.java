package com.rushi.springboot_hospital_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.rushi.springboot_hospital_management_system.dto.Hospital;
import com.rushi.springboot_hospital_management_system.service.HospitalService;
import com.rushi.springboot_hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;


@Controller
@Tag(name = "Hospital API's",description = "CRUD Opration's performed on Hospital")
public class HospitalController {
	@Autowired
	private HospitalService hospitalService;

	@Operation(
			summary = "Save New Hospital",
			description = "This Api help us to store hospitals in the database"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "200",description = "Hospital is saved"),
					@ApiResponse(responseCode = "400",description = "Invalid input")
			}
			)
	@PostMapping("/saveHospital")
	public ResponseEntity<ResponseStructure<Hospital>> saveHospital(@RequestBody Hospital hospital) {
		return hospitalService.saveHospital(hospital);
	}
	

	@Operation(
			summary = " Get All Hospitals",
			description = "This Api help us to fetch all existing hospitals from  database"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "200",description = "Hospitals are fetche"),
					@ApiResponse(responseCode = "404",description = "Hospitals are not found")
			}
			)
	@GetMapping("/getHospital")
	public ResponseEntity<ResponseStructure<List<Hospital>>> getHospital() {
		return hospitalService.getHospital();
	}
	
	@Operation(
			summary = "Update Hospital",
			description ="This Api help us to update existing hospital with the help of ID"
			)
	
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "200",description = "Hospital is updated"),
					@ApiResponse(responseCode = "404",description = "Hospital is not found")
				
			}
			)
	
	@PutMapping("/updateHospital")
	public ResponseEntity<ResponseStructure<Hospital>> updateHospital(@RequestParam int id,@RequestBody Hospital hospital) {
		return hospitalService.updateHospital(id,hospital);
	}

	@Operation(
			summary = "Update name of the  Hospital",
			description ="This Api help us to update  name ofexisting hospital with the help of ID"
			)
	
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "200",description = "Hospital name is updated"),
					@ApiResponse(responseCode = "404",description = "Hospital is not found")
				
			}
			) 
	@PatchMapping("/updateHospitalName")
	public ResponseEntity<ResponseStructure<Hospital>> updateHospitalName(@RequestParam int id,@RequestParam String name) {	
		return hospitalService.updateHospitalName(id,name);
	}
	@Operation(
			summary = "Delete Hospital",
			description ="This Api help us to delete existing hospital with the help of ID"
			)
	
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "200",description = "Hospital is deleted"),
					@ApiResponse(responseCode = "404",description = "Hospital is not found")
				
			}
			) 
	@DeleteMapping("/deleteHospital")
	public ResponseEntity<ResponseStructure<Hospital>> deleteHospital(@RequestParam int id) {
		return hospitalService.deleteHospital(id);
	}
}
