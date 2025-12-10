package com.constructors;

public class Student {

	int sid;
	String sname;
	long phone;
	int age;

	// parameterized constructor
	Student(int sid, String sname, long phone, int age) {
		System.out.println("parameterized constructor  !");
		this.sid = sid;
		this.sname = sname;
		this.phone = phone;
		this.age = age;
	}

	// no arg constructor
	Student() {
		System.out.println("no arg constructor !");
		sid = 101;
		sname = "James";
		phone = 9999999999L;
		age = 5;
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		// The below object is created with the help of default constructors
		// The below object is created with the help of no-arg constructors
		Student s1 = new Student();
		s1.show();

		// While creating object, if we want to send values then we can go for
		// parameterized constructor
		Student s2 = new Student(102, "Srikanth", 9972677655L, 22);
		s2.show();

		Student s3 = new Student(103, "Vishwa", 8976645489L, 23);
		s3.show();

		Student s4 = new Student();
		s4.show();
	}

	void show() {
		System.out.println("*****************");
		System.out.println("Student ID :" + sid);
		System.out.println("Student Name :" + sname);
		System.out.println("Student Phone :" + phone);
		System.out.println("Student age : " + age);
	}
}
