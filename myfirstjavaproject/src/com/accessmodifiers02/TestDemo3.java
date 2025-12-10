package com.accessmodifiers02;

import com.accessmodifier01.TestDemo1;

public strictfp class TestDemo3 extends TestDemo1 {

	public static strictfp void main(String[] args) {
		System.out.println("main method started from Test Demo3 ");

		TestDemo1 t1 = new TestDemo1();

		TestDemo3 t = new TestDemo3();
		System.out.println(t.id4);
		System.out.println(t.name4);
		t.method4();

//		 Accessing the default data outside of the packages not possible.
//		System.out.println(t1.id2);
//		System.out.println(t1.name2);
//		t1.method2();

		// Accessing the public data within the class
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method3();

		// Accessing the protected data outside of the packages not possible.
//		System.out.println(t1.id4);
//		System.out.println(t1.name4);
//		t1.method4();

	}

}
