package com.languagefundamentals;

public class TestLiteralDemo2 {

	public static void main(String[] args) {

		TestLiteralDemo2 t = new TestLiteralDemo2();
		System.out.println(t);// Address of the object
		System.out.println(t.hashCode());
		int a = 0x372f7a8d;
		System.out.println(a);

		TestLiteralDemo2 t1 = new TestLiteralDemo2();
		System.out.println(t1);// Address of the object

		// Hexa-Deicmal Literals(16) 0 to 9 and a-f/ A-F
		// a=10, b=11, c=12, d=13, e=14, f=15

		int a1 = 123;
		int a2 = 0x123;
//		1*16^2+2*16^1+3*16^0 = 256+ 32 + 3 = 291 
		int a3 = 0Xabc;

//		10*16^2 +11*16^1 +12*16^0  = 2560 + 176 + 12 =2748
		int a4 = 0xbee;
//		int a5 = 0xbeer;//Syntax error on token "r", delete this token
		int a6 = 0x1a2b3c;

		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a4);// 3054
		System.out.println(a6);// 1715004

	}

}
