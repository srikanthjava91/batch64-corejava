package com.operators;

//Bitwise Operators 
//& | ^ ~
//<< >> >>> --> shift Operators 	
public class TestBitWiseOperators {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		
		System.out.println("*******^************");
		System.out.println(1 ^ 1);// 0
		System.out.println(1 ^ 0);// 1
		System.out.println(0 ^ 1);// 1
		System.out.println(0 ^ 0);// 0
		System.out.println("*******************");

		System.out.println("*******|************");
		System.out.println(1 | 1);// 1
		System.out.println(1 | 0);// 1
		System.out.println(0 | 1);// 1
		System.out.println(0 | 0);// 0
		System.out.println("*******************");

		System.out.println(true & true);
//		System.out.println(1 && 0);
		System.out.println(1 & 1);// 1
		System.out.println(1 & 0);// 0
		System.out.println(0 & 1);// 0
		System.out.println(0 & 0);// 0

		System.out.println("******** & ***********");
		System.out.println(45 & 9);//9
		System.out.println(178 & 67);
//		System.out.println(98 & 30);
//		System.out.println(85 & 23);

	}

}
