package com.javaintro;

//methods
public class TestDemo2 {

	// static method
	public static void show() {
		System.out.println("show method called !");
	}

	// static main method
	// main method called by the JVM
	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println("methods info ");

		TestDemo2 t1 = new TestDemo2();

		// calling the static method directly
		TestDemo2.show();

		// Cannot make a static reference to the non-static method display() from the
		// type TestDemo2
		// calling the instance method using object reference variable.
		t1.display();
	}

	// instance method
	void display() {
		System.out.println("display method called ");
	}
}
