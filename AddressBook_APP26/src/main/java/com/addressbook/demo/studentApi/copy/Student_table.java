package com.addressbook.demo.studentApi.copy;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
@Table
public class Student_table {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int student_id;
	
	private String student_name;
	private String address;
	private int percentage;
	private String branch;
	
	
	public int getStudent_id() {
		return student_id;
	}
	public void setStudent_id(int student_id) {
		this.student_id = student_id;
	}
	public String getStudent_name() {
		return student_name;
	}
	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getPercentage() {
		return percentage;
	}
	public void setPercentage(int percentage) {
		this.percentage = percentage;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	
	public Student_table() {
		// TODO Auto-generated constructor stub
	}
	
	public Student_table(String student_name, String address, int percentage, String branch) {
		super();
		this.student_name = student_name;
		this.address = address;
		this.percentage = percentage;
		this.branch = branch;
	}
	@Override
	public String toString() {
		return "Student_table [student_id=" + student_id + ", student_name=" + student_name + ", address=" + address
				+ ", percentage=" + percentage + ", branch=" + branch + "]";
	}

}
