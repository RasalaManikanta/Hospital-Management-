package com.mits.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mits.model.Patient;
import com.mits.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	@Autowired
	private PatientService pat;
	@PostMapping()
	public ResponseEntity<Patient> save_pas(@RequestBody Patient p)
	{
		Patient c=pat.savepat(p);
		return new ResponseEntity<Patient>(c,HttpStatus.CREATED);
		
	}
	@GetMapping()
	public  ResponseEntity<List<Patient>> all_get()
	{
		 List<Patient> all=pat.all_pat();
		 return new ResponseEntity<List<Patient>>(all,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Patient> get_by_id(@PathVariable Integer id)
	{
		Patient idp=pat.get_by_id(id);
		return new ResponseEntity<Patient>(idp,HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("/{id}")
	public  ResponseEntity<?> deleat_by_id(@PathVariable Integer id)
	{
		pat.delete_by_id(id);
		return new ResponseEntity<>("sucess deleated ",HttpStatus.OK);
		
		
//		boolean x=pat.is_exist(id);
//		if(x)
//		{
//			pat.delete_by_id(id);
//			
//			return new ResponseEntity<>("patient deleted", HttpStatus.OK);
//		}
//		else {
//			return new ResponseEntity<>("patient not found.", HttpStatus.NOT_FOUND);
//			
//		}
		
	}
	@PutMapping("/{id}")
	public ResponseEntity<?> update_the_pat(@PathVariable Integer id ,@RequestBody Patient p)
	{
//		try {
//Patient e = pat.get_by_id(id);
//			
//			
//			e.setName(p.getName());
//			e.setAge(p.getAge());
//			e.setGender(p.getGender());
//			e.setWeight(p.getWeight());
//			e.setDisease(p.getDisease());
//			
//	
//			if (p.getDoctor() != null) {
//				
//				e.setDoctor(p.getDoctor());
//			}
//			
//			
//			Patient updatedPatient = pat.savepat(e);
//			return new ResponseEntity<Patient>(updatedPatient, HttpStatus.OK);
//			
//		}
//		catch (Exception e) {
//			
//			return new ResponseEntity<>("Patient not found", HttpStatus.NOT_FOUND);
//		}
		 try {
		        Patient updatedPatient = pat.updatePatient(id, p);
		        return new ResponseEntity<>(updatedPatient, HttpStatus.OK);
		    } catch (Exception e) {
		        return new ResponseEntity<>("Patient not found", HttpStatus.NOT_FOUND);
		    }
		
	}
	  @PatchMapping("/{id}")
	    public ResponseEntity<?> patchUpdate(@PathVariable Integer id, @RequestBody Map<String, Object> updates) {
	       
	            Patient patchedPatient = pat.patchupdate(id, updates);
	            return new ResponseEntity<>(patchedPatient, HttpStatus.OK);
	       
	    }
}
