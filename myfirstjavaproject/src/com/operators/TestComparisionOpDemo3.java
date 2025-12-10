package com.operators;

//Comparison Operators will always return boolean expression
//== != < <= > >= 
//== Operator always checks values if the data is primitive types.
//== Operator always checks addresses if the data is String or Object data types.
//.equals() method always checks content of the String 
public class TestComparisionOpDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		int x = 10;
		int y = 20;
		int a = 10;

		System.out.println(x > y);// false
		System.out.println(x >= y);// false
		System.out.println(x < y);// true
		System.out.println(x <= y);// true
		System.out.println(x >= a);// true
		System.out.println(x <= a);// true

		System.out.println("-------------------");
		// String Literals --> SCP --> String Constant Pool
		String name = "Srikanth";
		String name1 = "Srikanth";

		// String Object --> Heap memory
		String name2 = new String("Srikanth");
		String name3 = new String("Java");
		String name4 = "Java";

		System.out.println(name);
		System.out.println(name1);
		System.out.println(name1);
		System.out.println(name3 == name4);

		System.out.println("*************");
		System.out.println(x == y);// false
		System.out.println(x == a);// true
		System.out.println(x != y);// true

		System.out.println("************");
		System.out.println(name == name1);// true
		System.out.println(name1 == name2);// false

		System.out.println(name1.equals(name2));
		System.out.println(name3.equals(name4));

	}

}
