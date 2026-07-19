package com.mits.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestControllerAdvice;




@RestControllerAdvice
public class Exception_manage {
	@ExceptionHandler(Invaled_Doctorid.class)
	public ResponseEntity<String> InvalidDoctorException( @PathVariable  Invaled_Doctorid ex) {
	    return new ResponseEntity<String>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(Invaled_patientid.class)
	public ResponseEntity<String> InvalidPatientException( @PathVariable  Invaled_patientid ex) {
	    return new ResponseEntity<String>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}

	
}
