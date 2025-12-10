package com.oops.abstraction;

public class TestAbsDemo {

	public static void main(String[] args) {

		In6 t = new TestIn1();
		t.method1();
		t.method2();

		System.out.println("*********");
		In6 t2 = new TestIn2();
		t2.method5();
		t2.method6();
		
		System.out.println("*********");
		TestAbs t3 = new TestIn3();
		t3.method3();
		t3.method4();
		t3.welcome();

	}
}
