package com.operators;

//++a  pre Increment 
//--a pre decrement 
//-a unary minus 
//+a unary plus 

// a-- post decrement 
//a++ post increment
public class TestUnaryOperators {

	public static void main(String[] args) {
		int a = 5;
		int b = 6;
		// 5 + 6 + 5 + 6 = 22
		System.out.println(a++ + b-- + --a + ++b);

		// 5 + 7 - 5 + 7 = 14
		System.out.println(a++ + ++b - --a + b--);

		// 6 + 7 + 7 + 8
		System.out.println(++a + ++b + ++a + ++b);

//		System.out.println(-a);// -5
//		System.out.println(+b);// 6

		// ++a or a++ = a= a+1
		// ++b or b++ = b = b+1
		System.out.println(a++);// 5 --> 6
		System.out.println(b++);// 6 --> 7

		// --a or a-- = a = a-1
		// --b or b-- = b= b-1
		System.out.println(a--);// 6 --> 5
		System.out.println(b--);// 7 --> 6
//
		System.out.println(++a);// 6
		System.out.println(++b);// 7
//
		System.out.println(--a);// 5
		System.out.println(--b);// 6
//
		System.out.println(a + 10);// 15
		System.out.println(b + 20);// 26
//
		System.out.println("A vlaue :" + a);// 5
		System.out.println("B vlaue :" + b);// 6
	}
}
