package com.javaintro;

//variables
public class TestDemo1 {
	static int a = 10;
	int b;

	public static void main(String[] args) {
		System.out.println("variables info !");
		TestDemo1 t = new TestDemo1();
		System.out.println(a);// 10
		// Cannot make a static reference to the non-static field b
		System.out.println(t.b);
	}

}
