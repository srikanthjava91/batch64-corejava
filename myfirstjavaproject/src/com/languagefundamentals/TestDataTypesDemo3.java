package com.languagefundamentals;

class Employee {
	int eid = 1;
	String ename = "Ajay";
	double eSal = 700000.00;
	int age = 22;
	Address address = new Address();

}

class Address {
	String flat = "123";
	String plot = "LIG";
	long pincode = 500072;
	String city = "HYD";

}

public class TestDataTypesDemo3 {

	public static void main(String[] args) {

		Employee e = new Employee();

		System.out.println(e);

		System.out.println(e.eid); // 0 --> 1
		System.out.println(e.ename);// null --> Ajay
		System.out.println(e.eSal);// 0.0 --> 700000
		System.out.println(e.age);// 0 -> 22
		System.out.println(e.address);// null -->
		
		System.out.println("Address details : ");
		System.out.println(e.address.flat);
		System.out.println(e.address.plot);
		System.out.println(e.address.pincode);
		System.out.println(e.address.city);

	}

}
