package com.languagefundamentals;

//byte --> short --> int --> long --> float 
public class TestLiteralsDemo3 {

	public static void main(String[] args) {

		float f = 10;
		float f1 = 123;
		float f2 = 0123;
		float f3 = 0x123;
//		float f4 = 0123.5;//Type mismatch: cannot convert from double to float
		float f5 = 0123.5F;
		float f6 = 100F;
		float f7 = 100.756F;
//		float f8 = 100.756;///Type mismatch: cannot convert from double to float
		float f9 = 0xabc;
		float f10 = 0x1F;
//		float f11 = 0x34.56F;//Invalid hex literal number
		
		System.out.println("*************");
		double d1 = 123D;
		double d2 = 123;
		System.out.println(d1);
		System.out.println(d2);

		System.out.println(f);// 10.0
		System.out.println(f1);// 123.0
		System.out.println(f2);// 83.0
		System.out.println(f3);// 291.0
		System.out.println(f5);// 123.5
		System.out.println(f6);//100.0
		System.out.println(f7);//100.756
		System.out.println(f9);
		System.out.println(f10);
//		System.out.println(f11);
	}

}
