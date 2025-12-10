package com.javaintro;

//blocks
public class TestDemo3 {

	static TestDemo3 t = new TestDemo3();

	// static block
	static {
		System.out.println("Hello static block1");
	}

	public static void main(String[] args) {
		System.out.println("Hello main method");

	}

	// instance block
	{
		System.out.println("Hello instance block");
		TestDemo3 t = new TestDemo3();
	}
}
