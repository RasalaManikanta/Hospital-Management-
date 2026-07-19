package com.mits.exception;

public class Invaled_Doctorid  extends RuntimeException	 {
	private String msg;

	public Invaled_Doctorid(String msg) {
		super();
		this.msg=msg;
	}
	@Override
	public String getMessage() {
		return msg;
	}

	

}
