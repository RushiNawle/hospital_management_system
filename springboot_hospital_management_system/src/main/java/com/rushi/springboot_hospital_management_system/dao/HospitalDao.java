package com.rushi.springboot_hospital_management_system.dao;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.rushi.springboot_hospital_management_system.dto.Doctor;
import com.rushi.springboot_hospital_management_system.dto.Hospital;
import com.rushi.springboot_hospital_management_system.dto.Patient;
import com.rushi.springboot_hospital_management_system.dto.Ward;
import com.rushi.springboot_hospital_management_system.exception.IdNotFoundException;
import com.rushi.springboot_hospital_management_system.repository.HospitalRepo;

@Repository
public class HospitalDao {

	@Autowired
	HospitalRepo hospitalRepo;

	public Hospital saveHospital(Hospital hospital) {
		// TODO Auto-generated method stub
		return hospitalRepo.save(hospital);
	}

	public List<Hospital> getHospital() {
		// TODO Auto-generated method stub
		return hospitalRepo.findAll();
	}

	public Hospital updateHospital(int id, Hospital hospital) {
		// TODO Auto-generated method stub
//		 Fetch hospital from DB
		Hospital dbHospital = hospitalRepo.findById(id)
				.orElseThrow(() -> new IdNotFoundException("Given Id is no found"));
		if (dbHospital != null) {
//			 Copy hospital id so Hibernate knows it's an update
			hospital.setId(dbHospital.getId());

//			Loop over wards in the given hospital object
			for (Ward ward : hospital.getHospital_wards()) {

//				Loop over wards in the dbHospital object 
				for (Ward dbWard : dbHospital.getHospital_wards()) {
//					Match wards by name (or some unique field)
					if (ward.getWard_name().equalsIgnoreCase(dbWard.getWard_name())) {

						ward.setId(dbWard.getId());
					}
//					Loop over patient in this ward
					for (Patient patient : ward.getPatients()) {

						for (Patient dbPatient : dbWard.getPatients()) {

							if (patient.getAdhar_id().equalsIgnoreCase(dbPatient.getAdhar_id())) {
								patient.setId(dbPatient.getId());
							}
						}
					}

//					Loop over doctors in this ward

					for (Doctor doctor : ward.getDoctors()) {

						for (Doctor dbDoctor : dbWard.getDoctors()) {

							if (doctor.getDr_id().equalsIgnoreCase(dbDoctor.getDr_id())) {

								doctor.setId(dbDoctor.getId());
							}
						}
					}
				}
			}
		}
		return hospitalRepo.save(hospital);
	}

	public Hospital deleteHospital(int id) {
		// TODO Auto-generated method stub
		Hospital dbHospital = hospitalRepo.findById(id)
				.orElseThrow(() -> new IdNotFoundException("Given id is not found"));

		hospitalRepo.delete(dbHospital);

		return dbHospital;
	}

	public Hospital updateHospitalName(int id, String name) {
		// TODO Auto-generated method stub
		Hospital hospital=hospitalRepo.findById(id).orElseThrow(()->new IdNotFoundException("Given ID is not found"));
		hospital.setHospital_name(name);
		hospitalRepo.save(hospital);
		return hospital;
	}
}
