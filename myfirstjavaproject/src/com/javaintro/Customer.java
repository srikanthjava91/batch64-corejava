package com.javaintro;

public class Customer {

	// instance data
	int cid;
	String cName;

	// static data
	static int orgId = 666;
	static String orgName = "Vcube";

	static void method1() {
		System.out.println("Hello method1 ");
	}

	void method2() {
		System.out.println("Hello method2 ");
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		Customer c1 = new Customer();
		c1.cid = 1;
		c1.cName = "Asif";

		System.out.println(orgId);
		System.out.println(orgName);
		method1();

		System.out.println(c1.cid);
		System.out.println(c1.cName);

		System.out.println("*********************");
		Customer c2 = new Customer();
		c2.cid = 2;
		c2.cName = "Ameer";
		System.out.println(c2.cid);
		System.out.println(c2.cName);
		System.out.println(orgId);
		System.out.println(orgName);
		c2.method2();

		System.out.println("*********************");
		Customer c3 = new Customer();
		System.out.println(c3.cid);
		System.out.println(c3.cName);
		System.out.println(orgId);
		System.out.println(orgName);

	}
}
