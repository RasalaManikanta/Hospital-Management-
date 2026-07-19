package com.mits.exception;

public class Invaled_patientid extends RuntimeException {
	String ms;
	

	public Invaled_patientid(String ms) {
		super();
		this.ms = ms;
	}

@Override
	public String getMessage() {
		return ms;
	}

	
	

}
