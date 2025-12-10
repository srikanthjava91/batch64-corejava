package com.operators;

public class TestInstanceOfOpDemo {

	public static void main(String[] args) {

		Integer i1 = 10;
		String name = "Srikanth";

		System.out.println(i1 instanceof Integer);// true
		System.out.println(i1 instanceof Number);// true
		System.out.println(i1 instanceof Object);// true
		System.out.println(null instanceof Integer);

		System.out.println("*****************************");
//		CE:  Incompatible conditional operand types String and Number
//		System.out.println(name instanceof Number);

		System.out.println(name instanceof String);// true
		System.out.println(name instanceof Object);// true
		System.out.println(null instanceof String);

	}
}
