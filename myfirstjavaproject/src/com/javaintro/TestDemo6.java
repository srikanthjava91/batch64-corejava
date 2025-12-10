package com.javaintro;

//Synchronous process, That means executing one after another or line by line .
//the below total program running with the Thread name is called main Thread.
public class TestDemo6 {

	static TestDemo6 t = new TestDemo6();

	public static void main(String[] args) {
		System.out.println("main method started !!");
		// calling static method
		TestDemo6.method1();

		System.out.println("main method Ended !!");
	}

	// In static method, we can call instance method by using objects.
	// we cannot call directly
	static void method1() {
		System.out.println("Hello method1 !!");
		t.method5();

	}

	static void method2() {
		System.out.println("Hello method2 !!");
		t.method6();

	}

	static void method3() {
		System.out.println("Hello method3 !!");
		t.method7();

	}

	static void method4() {
		System.out.println("Hello method4 !!");
		TestDemo6 t = new TestDemo6();
		t.method8();

	}

	// In instance method, we can call static methods directly
	void method5() {
		System.out.println("Hello method5 !!");
		method2();
	}

	void method6() {
		System.out.println("Hello method6 !!");
		method3();
	}

	void method7() {
		System.out.println("Hello method7 !!");
		method4();
	}

	// In instance we can call instance methods directly.
	void method8() {
		System.out.println("Hello method8 !!");
		method9();
	}

	void method9() {
		System.out.println("Hello method9 !!");
	}

}
