package com.operators;

//Assignment Operators : = += -= *= /= %= 
public class TestAssignmentOpDemo2 {

	public static void main(String[] args) {

		int x = 10;
		int result = 0;

//		result = x + 5.5;//Type mismatch: cannot convert from double to int
		result += 5.5;// result = result + 5.5;
		System.out.println(result);// 5

//		result = result - 2.5;//Type mismatch: cannot convert from double to int
		result -= 2.5;
		System.out.println(result);// 2

		result *= 3.5;
		System.out.println(result);// 7

		result /= 2.5;
		System.out.println(result);// 2

		result %= 2.5;
		System.out.println(result);// 2
	}
}
