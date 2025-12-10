package com.accessmodifier01;

public class TestDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started from TestDemo2 ");

		// Accessing the private data outside of the class is not possible
		TestDemo1 t1 = new TestDemo1();
//		System.out.println(t1.id1);
//		System.out.println(t1.name1);
//		t1.method1();

		// Accessing the default data within the package
		System.out.println(t1.id2);
		System.out.println(t1.name2);
		t1.method2();

		// Accessing the public data within the package
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method3();

		// Accessing the protected data within the package
		System.out.println(t1.id4);
		System.out.println(t1.name4);
		t1.method4();

	}
}
