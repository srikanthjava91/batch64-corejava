package com.languagefundamentals;

import java.math.BigInteger;
import java.math.BigDecimal;

class Dog {
	String name = "Puppy";

}

public class TestDataTypesDemo2 {

//	Converting Primitive to Wrapper Object Data Types is the concept of Auto-Boxing.
	Integer i = 100;// primitive int can convert to Integer Wrapper Object
	Character c = 'A';//// char can convert to Character
	String s = "Srikanth";// String Literals
	String s1 = new String("Java");

	BigInteger bi = new BigInteger("765435678908765435677654345678876");
	BigInteger bi1 = new BigInteger("2");

	String s2 = new String();

	BigDecimal bd;
//	Dog d = "Puppy";//Type mismatch: cannot convert from String to Dog
	Dog d1 = new Dog();

	public static void main(String[] args) {

		System.out.println("main method strated !");

		Integer i1 = 10;// Converting Primitive to Wrapper : Auto-Boxing
		int i2 = i1; // Converting Wrapper to Primitive : Auto-Unboxing

		TestDataTypesDemo2 t = new TestDataTypesDemo2();

		System.out.println(t.i);
		System.out.println(t.c);
		System.out.println(t.s);
		System.out.println(t.s1);
		System.out.println(t.d1.name);

		System.out.println(2 * 4);// 8
//		The operator + is undefined for the argument type(s) 
//		java.math.BigInteger, java.math.BigInteger
//		The operator * is undefined for the argument type(s) 
//		java.math.BigInteger, java.math.BigInteger
//		System.out.println(t.bi * t.bi1);

		System.out.println(t.bi.add(t.bi1));
		System.out.println(t.bi.multiply(t.bi1));

		System.out.println(t.bd);
		System.out.println(t.bi);
		System.out.println(t);

		System.out.println("main method ended !");
	}

}
