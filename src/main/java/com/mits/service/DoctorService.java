package com.mits.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mits.exception.Invaled_Doctorid;
import com.mits.model.Doctor;
import com.mits.repository.DoctorRepository;

@Service
public class DoctorService {
	@Autowired
	private DoctorRepository d_s;

	public Doctor save_doc(Doctor d) {
		return d_s.save(d);
		
	}

	public List<Doctor> fndAll() {
	return 	d_s.findAll();
	}
//
//	public Doctor find_by_id(Integer id) {
//		return (Doctor) d_s.findById(id);
//	}

	public Doctor find_by_id(Integer id) {
		return d_s.findById(id).orElseThrow(()->new Invaled_Doctorid("enter id"));
	}
	

	public void delete_by_id(Integer id) {
		d_s.deleteById(id);
	}

	public boolean is_exist(Integer id) {
		return d_s.existsById(id);
	}

	public Doctor updateDoctor(int id, Doctor doctor) {
		Doctor existingDoctor = d_s.findById(id).orElse(null);

		if (existingDoctor != null) {
			existingDoctor.setName(doctor.getName());
			existingDoctor.setAge(doctor.getAge());
			existingDoctor.setEmail(doctor.getEmail());
			existingDoctor.setSpecialization(doctor.getSpecialization());
			existingDoctor.setGender(doctor.getGender());
			existingDoctor.setMobile(doctor.getMobile());
			existingDoctor.setFees(doctor.getFees());
			existingDoctor.setExperience(doctor.getExperience());
			
			return d_s.save(existingDoctor);
		}
		return null;
    }

	public Doctor patchupdate(Integer id, Map<String, Object> udate) {
	 Doctor d=find_by_id(id);
	 if(udate.containsKey("name"))
	 {
		 d.setName((String)udate.get("name"));
	 }
	 if(udate.containsKey("age"))
	 {
		 d.setAge((Integer)udate.get("age"));
		
	 }
	 if(udate.containsKey("email"))
	 {
		 d.setEmail((String)udate.get("email"));
	 }
	 if (udate.containsKey("specialization")) {
			d.setSpecialization((String) udate.get("specialization"));
		}
		if (udate.containsKey("gender")) {
			d.setGender((String) udate.get("gender"));
		}
		if (udate.containsKey("mobile")) {
			d.setMobile((String) udate.get("mobile"));
		}
		if (udate.containsKey("fees")) {
			
			d.setFees(((Number) udate.get("fees")).doubleValue()); 
		}
		if (udate.containsKey("experience")) {
			d.setExperience((Integer) udate.get("experience"));
		}
		d_s.save(d);
		return d;
	}
	

	
	


}
