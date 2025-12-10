package com.logicalstatements.loops;

//Q) WAP to do swapping using third variable & without using third variable.?
public class TestLPDemo8 {

	public static void main(String[] args) {

		int x = 10;
		int y = 20;

		x = x + y;// 30
		y = x - y;// 10
		x = x - y;// 20

		System.out.println("X value  :" + x);
		System.out.println("Y value  :" + y);

		System.out.println("*********************");
		int a = 10;
		int b = 20;
		int temp = 0;

		temp = a;
		a = b;
		b = temp;

		System.out.println("A value  : " + a);
		System.out.println("B value  : " + b);

	}

}
