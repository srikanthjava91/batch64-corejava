package com.javaintro;

public class TestDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		TestDemo4 t1 = new TestDemo4();

		TestDemo4 t2 = new TestDemo4();

		TestDemo4 t3 = new TestDemo4();

	}

	static {
		System.out.println("Hello static block !");
	}

	{
		System.out.println("Hello instance block ");
	}

}
