package com.spring.mvc.orm.entities;

public class Address {
	
	private String street;
	private Long pincode;
	
	public final String getStreet() {
		return street;
	}

	public final void setStreet(String street) {
		this.street = street;
	}



	public final Long getPincode() {
		return pincode;
	}



	public final void setPincode(Long pincode) {
		this.pincode = pincode;
	}



	@Override
	public String toString() {
		return "Address [street=" + street + ", pincode=" + pincode + "]";
	}
	
	
	

}
