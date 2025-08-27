package com.spring.mvc.orm.entities;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

public class Student {

	private String name;
	private Long id;
	private List<String> courses;
	private String gender;
	private String type;
	
	private Address address;
	
//	in spring 6+ with jakarta, dob is not automatically converted to string in javax there was implicit converter so using converting explicitly using @initbinder in controller //	in spring 6+ with jakarta, dob is not automatically converted to string in javax there was implicit converter so using converting explicitly using @initbinder	

	public final Address getAddress() {
		return address;
	}
	public final void setAddress(Address address) {
		this.address = address;
	}

	@DateTimeFormat(pattern = "yyyy-MM-dd")
		private Date dob;
	
	public final String getName() {
		return name;
	}
	public final void setName(String name) {
		this.name = name;
	}
	public final Long getId() {
		return id;
	}
	public final void setId(Long id) {
		this.id = id;
	}
	public final Date getDob() {
		return dob;
	}
	public final void setDob(Date dob) {
		this.dob = dob;
	}
	public final List<String> getCourses() {
		return courses;
	}
	public final void setCourses(List<String> courses) {
		this.courses = courses;
	}
	public final String getGender() {
		return gender;
	}
	public final void setGender(String gender) {
		this.gender = gender;
	}
	public final String getType() {
		return type;
	}
	public final void setType(String type) {
		this.type = type;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", courses=" + courses + ", gender=" + gender + ", type=" + type
				+ ", address=" + address + ", dob=" + dob + "]";
	}
	
	
}
