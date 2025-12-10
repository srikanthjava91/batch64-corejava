package com.arrays;

public class TestArrDemo7 {

	public static void main(String[] args) {

		int a1[] = { 10, 20, 30 };
		int a1Len = a1.length;// 3

		int b1[] = { 40, 50, 60 };
		int b1Len = b1.length;// 3

		int c1[] = new int[a1Len + b1Len];

		for (int i = 0; i < a1Len; i++) {
			c1[i] = a1[i];
		}

		for (int i = 0; i < b1Len; i++) {
			c1[a1Len + i] = b1[i];
		}

		for (int c : c1) {
			System.out.print(c + " ");
		}

	}

}
