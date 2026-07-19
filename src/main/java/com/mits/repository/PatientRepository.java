package com.mits.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mits.model.Patient;

public interface PatientRepository  extends JpaRepository<Patient, Integer>{

}
