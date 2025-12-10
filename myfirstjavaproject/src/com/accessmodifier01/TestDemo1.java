package com.accessmodifier01;

public class TestDemo1 {

//	 private TestDemo1(){
//		 
//	 }

	// <default> scope no arg constructor
//	TestDemo1() {
//
//	}

	// instance block
	{
		System.out.println("instance block ");
	}

	// static block
	static {
		System.out.println("static block ");
	}

	// public data memebers
	public int id3 = 1;
	public String name3 = "rahul";

	public void method3() {
		System.out.println("Hello method3 !");
	}

	// <default> data members
	int id2 = 77;
	String name2 = "Gill";

	void method2() {
		System.out.println("Hello method 2");
	}

//private data memebers 
	private int id1 = 4;
	private String name1 = "Abhishek";

	private void method1() {
		System.out.println("hello method1");
	}

	protected int id4 = 33;
	protected String name4 = "Hardhik";

	protected void method4() {
		System.out.println("hello method4 ");
	}

	public static void main(String[] args) {
		System.out.println("main method started ");

		// Accessing the private data within the class
		TestDemo1 t1 = new TestDemo1();
		System.out.println(t1.id1);
		System.out.println(t1.name1);
		t1.method1();

		// Accessing the default data within the class
		System.out.println(t1.id2);
		System.out.println(t1.name2);
		t1.method2();

		// Accessing the public data within the class
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method3();

		// Accessing the protected data within the class
		System.out.println(t1.id4);
		System.out.println(t1.name4);
		t1.method4();

	}
}
