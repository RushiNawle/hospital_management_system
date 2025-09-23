package com.rushi.springboot_hospital_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.rushi.springboot_hospital_management_system.dto.Doctor;
import com.rushi.springboot_hospital_management_system.service.DoctorService;
import com.rushi.springboot_hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@Tag(name = "Doctor API's ",description = "CRUD Operation's performed on Doctor")
public class DoctorController {

	@Autowired
	DoctorService doctorService;

	@Operation(
			summary = "Get All Doctors list",
			description = "This Api help us to fetch all Doctors present in the Database"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "202",description = "Doctor's are fetch"),
					@ApiResponse(responseCode = "400",description = "Invalid Data")
					
			}
			)
	@GetMapping("/getAllDoctors")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctors() {
		return doctorService.getAllDoctors();
	}
	
	@Operation(
			summary = "Find doctor by id",
			description = "This Api help us to find Doctor with given id"
			)
	
	@ApiResponses(
		value = {
				@ApiResponse(responseCode = "202",description = "Doctor is found by given id"),
				@ApiResponse(responseCode = "404",description = "Given Id Not found")
				
		}
			)

	@GetMapping("/getDoctorById")
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorById(@RequestParam int id) {
		return doctorService.getDoctorById(id);
	}

	@Operation(
			summary = "Find doctor by Ward",
			description = "This Api help us to find Doctor with given ward name"
			)
	
	@ApiResponses(
		value = {
				@ApiResponse(responseCode = "202",description = "Doctor is found by given ward name"),
				@ApiResponse(responseCode = "404",description = "Given ward Not found")
				
		}
			)
	
	@GetMapping("/getDoctorsByWard")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByWard(@RequestParam String ward_name) {
		return doctorService.getDoctorsByWard(ward_name);
	}
	@Operation(
			summary = "Update doctor name",
			description = "This Api help us to update Doctor name"
			)
	
	@ApiResponses(
		value = {
				@ApiResponse(responseCode = "202",description = "Doctor name is updated"),
				@ApiResponse(responseCode = "404",description = "given id Not found")
				
		}
			)
	@PatchMapping("/updateDoctorName")
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctorName(@RequestParam String name, @RequestParam int id) {
		return doctorService.updateDoctorName(name, id);
	}
	
	@Operation(
			summary = "Update doctor by id",
			description = "This Api help us to find Doctor with given id"
			)
	
	@ApiResponses(
		value = {
				@ApiResponse(responseCode = "202",description = "Doctor is found by given id"),
				@ApiResponse(responseCode = "404",description = "Given Id Not found")
				
		}
			)
	@PutMapping("/updateDoctor")
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(@RequestParam int id,@RequestBody Doctor doctor) {
		return doctorService.updateDoctor(id,doctor);
	}
	@Operation(
			summary = "Delete doctor by id",
			description = "This Api help us to Delete Doctor with given id"
			)
	
	@ApiResponses(
		value = {
				@ApiResponse(responseCode = "202",description = "Doctor is deleted by given id"),
				@ApiResponse(responseCode = "404",description = "Given Id Not found")
				
		}
			)
	@DeleteMapping("/deleteDoctor")
	public ResponseEntity<ResponseStructure<Doctor>> deleteDoctor(@RequestParam int id) {
		return doctorService.deleteDoctor(id);
	}
}
