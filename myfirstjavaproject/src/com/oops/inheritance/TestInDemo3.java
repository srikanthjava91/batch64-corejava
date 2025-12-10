package com.oops.inheritance;

class TestA {

	TestA() {
		System.out.println("Hello TestA");
	}

	int a = 10;

	void method1() {
		System.out.println("Hello method1 !");
	}
}

class TestB extends TestA {
	int b = 20;

	void method2() {
		System.out.println("Hello Method2 !");
	}

}

class TestC extends TestB {
	int c = 30;

	void method3() {
		System.out.println("Hello method3 !");
	}
}

class TestD extends TestC {
	int d = 40;

	void method4() {
		System.out.println("Hello method4 !");
	}
}

public class TestInDemo3 {

	public static void main(String[] args) {

		TestD t2 = new TestD();
		System.out.println(t2.a);
		System.out.println(t2.b);
		System.out.println(t2.c);
		System.out.println(t2.d);
		t2.method1();
		t2.method2();
		t2.method3();
		t2.method4();
	}

}
