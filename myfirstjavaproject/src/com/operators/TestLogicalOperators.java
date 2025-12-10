package com.operators;

//Logical Operators 
//&& || !
//Note :  all logical operators will work for boolean expressions only but not for primitive or object data
public class TestLogicalOperators {

	public static void main(String[] args) {
		System.out.println("main method started ");

		int a = 10;
		int b = 20;
		int c = 30;

		String name = "Srikanth";
		String name1 = "Java";
//		/The operator > is undefined for the argument type(s) java.lang.String, java.lang.String
//		System.out.println(name > name1);

		System.out.println("********* !**********");
		System.out.println(!true);
		System.out.println(!(a < b));
		System.out.println("********* !**********");

		System.out.println(true || true);// true
		System.out.println(true || false);// true
		System.out.println(false || true);// true
		System.out.println(false || false);// false
		System.out.println("********* || *********");
		System.out.println(a < b || a < c);// true
		System.out.println(a < b || a > c);// true
		System.out.println(a > c || a < b);// true
		System.out.println(a > c || a > b);// false

		System.out.println(true && true);// true
		System.out.println(true && false);// false
		System.out.println(false && true);// false
		System.out.println(false && false);// false
		System.out.println("********&&*****************");
		System.out.println(a > b);
		System.out.println(a < b && a < c && c > a);// true
		System.out.println(a < b && a > c);// false
		System.out.println(a > b && a < b);// false
		System.out.println(a > b && a > c);// false

	}

}
