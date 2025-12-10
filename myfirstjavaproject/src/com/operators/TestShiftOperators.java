package com.operators;

public class TestShiftOperators {

	public static void main(String[] args) {
		int a = 65;
		int b = 2;

		System.out.println(a << b);// 520
		System.out.println(a >> b);// 8
		System.out.println(a >>> b);// 8
	}
}
