package com.rushi.springboot_hospital_management_system.exception;

public class NameNotFoundException extends RuntimeException{

	final String msg;
	public NameNotFoundException(String msg) {
		// TODO Auto-generated constructor stub
		super(msg);
		this.msg=msg;
	}
	
	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return this.msg;
	}
}
