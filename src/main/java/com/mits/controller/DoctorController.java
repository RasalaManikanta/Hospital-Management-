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

import com.mits.model.Doctor;
import com.mits.service.DoctorService;



@RestController
@RequestMapping("/doctor")
public class DoctorController {
	@Autowired
	private DoctorService doc;
	
	
	
	@PostMapping
	public ResponseEntity<Doctor> save_doc(@RequestBody Doctor d) {
		
	Doctor dp=doc.save_doc(d);
	return new ResponseEntity<Doctor>(dp,HttpStatus.CREATED);
		
	}
	@GetMapping()
	public  ResponseEntity<List<Doctor>> getMethodName() {
		List<Doctor> list=doc.fndAll();
		return new ResponseEntity<List<Doctor>>(list,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public  ResponseEntity<Doctor> find_by_id(@PathVariable Integer id)
	{
		Doctor dp=doc.find_by_id(id);
		return new ResponseEntity<Doctor>(dp,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete_by_id(@PathVariable Integer id) {
		boolean x=doc.is_exist(id);
		if(x)
		{
			doc.delete_by_id(id);
			
			return new ResponseEntity<>("Doctor deleted", HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Doctor not found.", HttpStatus.NOT_FOUND);
			
		}
	}
	
//	@PutMapping("/{id}")
//	public ResponseEntity<?> update(@PathVariable Integer  id,@RequestBody Doctor p)
//	{
//		
//		try {
//			Doctor dp = doc.find_by_id(id);
//			
//			
//			
//			dp.setName(p.getName());
//			dp.setAge(p.getAge());
//			dp.setEmail(p.getEmail());
//			dp.setExperience(p.getExperience());
//			dp.setFees(p.getFees());
//			dp.setGender(p.getGender());
//			dp.setMobile(p.getMobile());
//			dp.setSpecialization(p.getSpecialization());
//			Doctor up = doc.save_doc(dp);
//			return new ResponseEntity<Doctor>(up, HttpStatus.OK);
//			
//			
//			
//		}
//		catch(Invaled_Doctorid e)
//		{
//			return new ResponseEntity<>("Doctor not found", HttpStatus.NOT_FOUND);
//		}
////		boolean x=doc.is_exist(id);
////		if(x)
////		{
////			Doctor dp=doc.find_by_id(id);
////			dp.setAge(p.getAge());
////			dp.setEmail(p.getEmail());
////			dp.setExperience(p.getExperience());
////			dp.setFees(p.getFees());
////			dp.setGender(p.getGender());
////			dp.setMobile(p.getMobile());
////			dp.setSpecialization(p.getSpecialization());
////			
////			Doctor up=doc.save_doc(dp);
////			return new ResponseEntity<Doctor>(dp,HttpStatus.CREATED);
////			
////		}
////		else {
////			return new ResponseEntity<>("Doctor deleted", HttpStatus.OK);
////			
////		}
//		
//		
//	}
	
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable int id, @RequestBody Doctor doctor) {
        Doctor updatedDoctor = doc.updateDoctor(id, doctor);
        return new ResponseEntity<>(updatedDoctor, HttpStatus.OK);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Doctor> paartialUpdate(@PathVariable Integer id ,@RequestBody Map<String,Object> udate)
    {
    	
    	Doctor updated=doc.patchupdate(id,udate);
    	return new ResponseEntity<>(updated, HttpStatus.CREATED);
    }
	

}
