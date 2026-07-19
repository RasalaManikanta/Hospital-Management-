package com.mits.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mits.exception.Invaled_patientid;
import com.mits.model.Doctor;
import com.mits.model.Patient;
import com.mits.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
	private PatientRepository p_s;

	public Patient savepat(Patient p) {
		return p_s.save(p);
	}

	public List<Patient> all_pat() {
		return p_s.findAll();
	}

	public Patient get_by_id(Integer id) {
		return p_s.findById(id).orElseThrow(()->new Invaled_patientid("not  patent is in vales "));
	}

	public boolean is_exist(Integer id) {
		return p_s.existsById(id);
	}

	public void delete_by_id(Integer id) {
		p_s.deleteById(id);
		
	}

	public Patient updatePatient(Integer id, Patient p) {
		Patient existingPatient = p_s.findById(id)
				.orElseThrow(() -> new Invaled_patientid("Patient not found with id: " + id));

		existingPatient.setName(p.getName());
		existingPatient.setAge(p.getAge());
		existingPatient.setGender(p.getGender());
		existingPatient.setWeight(p.getWeight());
		existingPatient.setDisease(p.getDisease());

		if (p.getDoctor() != null) {
			existingPatient.setDoctor(p.getDoctor());
		}

		return p_s.save(existingPatient);
	}
	public Patient patchupdate(Integer id, Map<String, Object> udate) {
		Patient d=get_by_id(id);
		 if(udate.containsKey("name"))
		 {
			 d.setName((String)udate.get("name"));
			// System.out.println(udate.get("name"));
		 }
		 if(udate.containsKey("age"))
		 {
			 d.setAge((Integer)udate.get("age"));
			
		 }
		 if (udate.containsKey("weight")) {
				
				d.setWeight(((Number) udate.get("weight")).doubleValue());
			}
			
		
	if (udate.containsKey("disease")) {
		d.setDisease((String) udate.get("disease"));
	}
//	if (udate.containsKey("doctorId")) {
//		Integer docId = (Integer) udate.get("doctorId");
//		
//		Doctor doc = doctorService.find_by_id(docId); 
//		d.setDoctor(doc);
//	}
	p_s.save(d);
	
	return d;
	
	}
		

	
}
