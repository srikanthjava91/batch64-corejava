package com.oops.inheritance;

class Student1 {
	String name;
	Address1 address;

	public Student1(String name, Address1 address) {
		this.name = name;
		this.address = address;
	}

	public Student1(Student1 student1) {
		this.name = student1.name;
		this.address = new Address1(student1.address);
	}

}

class Address1 {
	String city;

	public Address1(String city) {
		this.city = city;
	}

	public Address1(Address1 address1) {
		this.city = address1.city;
	}
}

public class TestDeepCopyDemo {

	public static void main(String[] args) {
		Address1 add = new Address1("Hyderabad");
		Student1 s1 = new Student1("Srikanth", add);
		System.out.println(s1.name);
		System.out.println(s1.address.city);

		Student1 s2 = new Student1(s1);
		System.out.println(s2.name);
		System.out.println(s2.address.city);
		
		System.out.println("**********************");
		s2.address.city = "Banglore";
		System.out.println(s2.address.city);
		
		System.out.println(s1.address.city);
		

	}

}
