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

import com.rushi.springboot_hospital_management_system.dto.Patient;
import com.rushi.springboot_hospital_management_system.service.PatientService;
import com.rushi.springboot_hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@Tag(name = "Patient API's",description = "CRUD operations perform on Patient")
public class PatientController {
	
	@Autowired
	PatientService patientService;
	
	@Operation(
			summary = "Fetch All Patient",
			description = "This Api help us to fetch all patient from Database"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "202",description = "All Patient fetch"),
					@ApiResponse(responseCode = "400",description = "Invalid Data")
			}
			)
	@GetMapping("/getAllPatients")
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatients() {
		return patientService.getAllPatients();
	}
	@Operation(
			summary = "Fetch Patient By Name",
			description = "This api help us to fetch Patient by given name"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "202",description = "Patient is fetch by given name"),
					@ApiResponse(responseCode = "404",description = "Given name is not found")
			}
			)
	@GetMapping("/getPatientByName")
	public ResponseEntity<ResponseStructure<Patient>> getPatientByName(@RequestParam String name) {
		return patientService.getPatientByName(name);
	}
	
	@Operation(
			summary = "Update Patient name",
			description = "This Api help us to update patient name"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "202",description = "Patient name is updated"),
					@ApiResponse(responseCode = "404",description = "Patient is not found by given id")
					
			}
			)
	
	@PatchMapping("/updatePatientName")
	public ResponseEntity<ResponseStructure<Patient>> updatePatientName(@RequestParam int id,@RequestParam String name) {
		return patientService.updatePatientName(id,name);
	}
	@Operation(
			summary = "Update Patient",
			description = "This api is help us to update Patient"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "202",description = "Patient is updated"),
					@ApiResponse(responseCode = "404",description = "Patient is not found with given id ")
			}
			)
	@PutMapping("/updatePatient")
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(@RequestParam int id,@RequestBody Patient patient) {
		return patientService.updatePatient(id,patient);
	}
	
	@Operation(
			summary = "Delete Patient",
			description = "This api help use to delete patient by it's id"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "202",description = "Patient is deleted"),
					@ApiResponse(responseCode = "404",description = "Patient is not found with given id ")
					
			}
			)
	@DeleteMapping("/deletePatient")
	public ResponseEntity<ResponseStructure<Patient>> deletePatient(@RequestParam int id) {
		return patientService.deletePatient(id);
	}
}
