package com.mits.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mits.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer>{

}
