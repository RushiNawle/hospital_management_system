package com.rushi.springboot_hospital_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.rushi.springboot_hospital_management_system.dto.Ward;
import com.rushi.springboot_hospital_management_system.service.WardService;
import com.rushi.springboot_hospital_management_system.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@Tag(name = "Ward API's",description = "Crud operation's performed on ward")
public class WardController {

	@Autowired
	WardService service;

	@Operation(
			summary = "Add new ward in existing Hospital",
			description = "This API help us to add ward in existing hospital"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "200",description ="Ward is added in the Hospital"),
					@ApiResponse(responseCode = "404",description = "Hospital is not found by given hospital id")
			}
			)
	@PostMapping("/addWard")
	public ResponseEntity<ResponseStructure<Ward>> addWard(@RequestParam int hospital_id, @RequestBody Ward ward) {
		return service.addWard(hospital_id, ward);
	}
	
	@Operation(
			summary = "Update Hospital Ward",
			description = "This api is help us to update ward using ward id"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "202",description = "Ward is updated"),
					@ApiResponse(responseCode = "404",description = "Ward is not found with given id")
			}
			)

	@PutMapping("/updateWard")
	public ResponseEntity<ResponseStructure<Ward>> updateWard(@RequestParam int ward_id, @RequestBody Ward ward) {

		return service.updateWard(ward_id, ward);
	}

	@Operation(
			summary = "fetch ward ",
			description = "This API is help us to fetch ward with the help of id"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "200",description = "Ward is fetched"),
					@ApiResponse(responseCode = "404",description = "Ward is not found by given id")
			}
			)
	@GetMapping("/findWardByid")
	public ResponseEntity<ResponseStructure<Ward>> findWardByid(@RequestParam int id) {

		return service.findWardByid(id);
	}
	
	@Operation(
			summary = "Find Ward By name",
			description = "This Api help us to fetch ward by given name"
			)

	@ApiResponses(
			value = {
				@ApiResponse(responseCode = "200",description = "ward is fetch by given name "),
				@ApiResponse(responseCode = "404",description = "Ward is not found by given name")
			}
			)
	
	@GetMapping("/findWardByName")
	public ResponseEntity<ResponseStructure<Ward>> findWardByName(@RequestParam String name) {
		return service.findWardByName(name);
		
	}
	
	@Operation(
			summary = "Delete Ward",
			description = "This API help us to delete ward by id"
			)
	@ApiResponses(
			value = {
					@ApiResponse(responseCode = "200",description = "Ward is Deleted Successfully"),
					@ApiResponse(responseCode = "404",description = "Ward is not found by id ")
			}
			)
			
	@DeleteMapping("/deleteWard")
	public ResponseEntity<ResponseStructure<Ward>> deleteWard(@RequestParam int id) {
		return service.deleteWard(id);
	}

}
