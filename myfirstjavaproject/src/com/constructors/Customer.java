package com.constructors;

public class Customer {

	int cid;
	String cname;
	static String orgName;

	Customer(int cid, String cname, String orgName) {
		System.out.println("parameterized constructor called ");
		this.cid = cid;
		this.cname = cname;
		this.orgName = orgName;
	}

	Customer() {
		System.out.println("no arg constructor called ");
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Customer c = new Customer(1, "Srikanth", "Vcube");
		c.show();

		Customer c1 = new Customer();
		c1.show();

	}

	void show() {
		System.out.println("Customer ID : " + cid);
		System.out.println("Customer name : " + cname);
		System.out.println("Customer Org Name : " + orgName);
	}
}
