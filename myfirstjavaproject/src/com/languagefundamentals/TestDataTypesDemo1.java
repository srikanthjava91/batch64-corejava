package com.languagefundamentals;

//byte short int long float double --> Implicit type casting
public class TestDataTypesDemo1 {

	byte b = 127;

	// if we store more than byte value, we will get CE.
	// Type mismatch: cannot convert from int to byte
	// By default, all RHS values compiler consider as int only.

	// -128 -127 -126 -125 .......... 0 1 2 3 4 5 6 ..... 127
	byte b1 = (byte) 257;//// Explicit type casting

	short s = b1;// byte can converts into short // Implicit Type casting

//	 Type mismatch: cannot convert from int to short
//	short s1 = 32768;
	short s1 = (short) 32769;//// Explicit type casting

	// The literal 2147483648 of type int is out of range
	int i = (int) 2147483649L;
	long l = 9223372036854775807L;
	long l1 = i;

	// Type mismatch: cannot convert from double to float
//	float f = 100.5;
	float f = 100.576546789876543F;
	double d = 100.576546789876543;

	float f1 = 7654325678907654324567897654F;

	char c = 'A';
	char c1 = '@';
	char c2 = '5';
	/// ASCII --> 65=A 66 =B .... 90=Z ---- 97=a 98= b .... 122=z
	char c3 = 65;// int can convert into char
	char c4 = 100;
	char c5 = 65535;

	// int i3 = 'A';

	boolean boo = true;
//	boolean b5 = TRUE;
//	boolean b2 = True;
//	boolean b3 = "true";
//	boolean b4 = "false";

//	boolean b6 = 0;
//	boolean b7 = 1;
	
	public static void main(String[] args) {
		System.out.println("main method started ");

		TestDataTypesDemo1 t1 = new TestDataTypesDemo1();

		System.out.println("byte value : " + t1.b);// 0
		System.out.println("byte value : " + t1.b1);// 0

		System.out.println("short value : " + t1.s);// 0
		System.out.println("short value : " + t1.s1);// 0

		System.out.println("int value : " + t1.i);// 0
		System.out.println("long value : " + t1.l);// 0

		System.out.println("float value : " + t1.f);// 0.0
		System.out.println("float value : " + t1.f1);// 0.0
		System.out.println("double value :" + t1.d);// 0.0

		System.out.println("char value : " + t1.c);//
		System.out.println("char value : " + t1.c1);//
		System.out.println("char value : " + t1.c2);//
		System.out.println("char value : " + t1.c3);//
		System.out.println("char value : " + t1.c4);//
		System.out.println("char value : " + t1.c5);//

		System.out.println("boolean value : " + t1.boo);// false
		
		if(t1.boo) {
			System.out.println("Good Morning !");
		}

	}
}
