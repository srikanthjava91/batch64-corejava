package com.constructors;

public class Employee {

	int eid;
	int age;
	String ename;
	double salary;

	Employee() {
		this(101); // calling one arg constructor from no arg constructor
		System.out.println("no arg constructor called !");

	}

	Employee(int eid) {
		this(eid, "Sai kiran");
		System.out.println("one arg parameterized constructor called");
		this.eid = eid;
	}

	Employee(int eid, String ename) {
		System.out.println("two arg parameterized constructor called");
		this.eid = eid;
		this.ename = ename;
	}

	Employee(int eid, int eage, String ename) {
		System.out.println("three arg parameterized constructor called");
	}

	Employee(int eid, int eage, String ename, double salary) {
		System.out.println("four arg parameterized constructor called");
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Employee e1 = new Employee();
		e1.show();
	}

	void show() {
		System.out.println("****************");
		System.out.println("ID : " + eid);
		System.out.println("Age : " + age);
		System.out.println("Name : " + ename);
		System.out.println("Salary  : " + salary);
	}

}
