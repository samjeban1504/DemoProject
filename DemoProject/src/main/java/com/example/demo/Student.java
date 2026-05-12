package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="studentTable")

public class Student {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer Student_id;
	private String Student_name;
	private String Student_email;
	private Long PhoneNumber;
	private String Student_Address;
	public int getStudent_id() {
		return Student_id;
	}
	public void setStudent_id(Integer student_id) {
		Student_id = student_id;
	}
	public String getStudent_name() {
		return Student_name;
	}
	public void setStudent_name(String student_name) {
		Student_name = student_name;
	}
	public String getStudent_email() {
		return Student_email;
	}
	public void setStudent_email(String student_email) {
		Student_email = student_email;
	}
	public Long getPhoneNumber() {
		return PhoneNumber;
	}
	public void setPhoneNumber(Long phoneNumber) {
		PhoneNumber = phoneNumber;
	}
	public String getStudent_Address() {
		return Student_Address;
	}
	public void setStudent_Address(String student_Address) {
		Student_Address = student_Address;
	}
	public Student( String student_name, String student_email, long phoneNumber,
			String student_Address) {
		super();

		Student_name = student_name;
		Student_email = student_email;
		PhoneNumber = phoneNumber;
		Student_Address = student_Address;
	}
	
	public Student() {
		super();
	}
	

}
