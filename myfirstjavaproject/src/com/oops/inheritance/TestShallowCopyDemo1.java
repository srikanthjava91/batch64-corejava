package com.oops.inheritance;

///A Shallow Copy in Java means creating a new object but copying only the field values — not the objects referenced inside.
//In other words:
//Primitive fields are copied as-is.
//Reference fields are copied by reference, not cloned.
//So both the original object and the shallow copy share the same reference for non-primitive fields.

//Both s1 and s2 share the same Address object.
//When we modify s2.address.city, it affects s1 also.
//This is shallow copy behavior.

class Student implements Cloneable {
	String name;
	Address address;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public Student(String name, Address address) {
		this.name = name;
		this.address = address;
	}

}

class Address {
	String city;

	public Address(String city) {
		this.city = city;
	}

}

public class TestShallowCopyDemo1 {

	public static void main(String[] args) throws CloneNotSupportedException {

		Address add = new Address("Hyderabad");
		Student s1 = new Student("Srikanth", add);
		System.out.println(s1.name);
		System.out.println(s1.address.city);

		System.out.println("After cloneing !");
		Student s2 = (Student) s1.clone();
		System.out.println(s2.name);
		System.out.println(s2.address.city);

		System.out.println("*********s2*******");
		s2.name = "Vijay";
		s2.address.city = "Vizag";
		System.out.println(s2.name);// Srikanth
		System.out.println(s2.address.city);// Vizag

		System.out.println("**********s1");
		System.out.println(s1.name);// Srikanth
		System.out.println(s1.address.city);// Vizag

	}

}
