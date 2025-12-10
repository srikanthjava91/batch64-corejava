package com.languagefundamentals;

public class TestDataTypesDemo4 {

	public static void main(String[] args) {

		String s = "Java";// String Literal --> SCP : String constant Pool
		String s1 = new String("Java");// String Object --> Heap Area
		String s2 = "Java";
		
		String s4 = "";
	
		String s3 = new String("Java");

		System.out.println(s);
		System.out.println(s1);
		System.out.println(s == s1);// false
		System.out.println(s == s2);//true
		System.out.println(s1 == s3);//false

		int a = 100;
		System.out.println(a);

		Integer i1 = a;// Auto-Boxing : Converting Primitive to Wrapper object data types
		System.out.println(i1);

		int a1 = i1; // Auto-Unboxing : Converting Wrapper oBject to Primitive data types
		System.out.println(a1);
	}

}
