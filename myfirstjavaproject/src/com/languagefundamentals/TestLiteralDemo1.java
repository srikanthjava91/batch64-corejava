package com.languagefundamentals;

public class TestLiteralDemo1 {

	public static void main(String[] args) {

		// Decimal Literals (10) --> 0 to 9
		int a1 = 123;
		int a2 = 1230;
		int a3 = 789;

		// Any number starts with 0 will consider as Octal Literal.
		// Octal representation(8) is from 0 to 7
		int a4 = 0123;

//		1*8^2 +2*8^1 +3*8^0 = 64 + 16 + 3 = 83
		int a5 = 0345;
		// 3*8^2 +4*8^1 +5*8^0 = 192 + 32 + 5 = 229

		int a6 = 0675;
		int a7 = 0456;
//		int a8 = 0865;//The literal 0865 of type int is out of range 

		System.out.println(a1);// 123
		System.out.println(a2);// 1230
		System.out.println(a3);// 789

		System.out.println(a4);// 83
		System.out.println(a5);// 229

		System.out.println(a6);// 445
		System.out.println(a7);// 302
//		System.out.println(a8);//565
	}
}
