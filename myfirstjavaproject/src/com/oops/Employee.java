package com.oops;

//DTO : Data Transfer Object 
//POJO : Plain Old Java Object 
//Model: Data Model
public class Employee {

	private int eid;
	private String ename;
	private double esal;
	private int eage;

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public double getEsal() {
		return esal;
	}

	public void setEsal(double esal) {
		this.esal = esal;
	}

	public int getEage() {
		return eage;
	}

	public void setEage(int eage) {
		this.eage = eage;
	}

//	setter methods & Getter methods

}
