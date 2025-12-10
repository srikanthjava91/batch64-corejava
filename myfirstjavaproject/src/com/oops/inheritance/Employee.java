package com.oops.inheritance;

public class Employee {
	int eid = 1;
	String ename = "Pradeep";

//	Returns a string representation of the object.
	@Override
	public String toString() {
		return "Employee[eid : " + eid + " Ename :" + ename + "]";
	}

	public static void main(String[] args) {

		Employee e1 = new Employee();
		System.out.println(e1);
		System.out.println(e1.toString());

	}

}
