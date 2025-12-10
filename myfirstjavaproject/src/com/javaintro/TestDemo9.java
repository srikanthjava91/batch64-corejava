package com.javaintro;

public class TestDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		TestDemo9 t = new TestDemo9();
		t.test1();
		//Cannot make a static reference to the non-static method test1() from the type TestDemo9
//		TestDemo9.test1();//invalid

		test3();// we can call directly
		TestDemo9.test3();// we call by using class name also ******
		
		//The static method test3() from the type TestDemo9 should be accessed in a static way
		t.test3();// we can call by using Object reference variable also.

	}

	void test1() {
		System.out.println("test1 called");
		test2();
	}

	void test2() {
		System.out.println("test1 called");
	}

	static void test3() {
		System.out.println("test3 called ");
	}

}
