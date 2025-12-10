package com.javaintro;

public class TestDemo10 {

	public static void main(String[] args) {
		// 4 bytes = 32 bits
		// 40 bytes = 320 bits
		int[] a = new int[10];
		test1();
	}

	static void test1() {
		System.out.println("test1 called ");
		test2();
	}

	static void test2() {
		System.out.println("test2 called ");
//		test1();
	}

}
