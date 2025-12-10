package com.arrays;

public class TestArrDemo8 {

	public static void main(String[] args) {

		int a1[] = { 10, 20, 30 };
		int a1Len = a1.length;// 3

		int b1[] = { 40, 50, 60 }; //70 80 90 
		int b1Len = b1.length;// 3

		int c1[] = new int[a1Len + b1Len];

		if (a1Len == b1Len) {
			for (int i = 0; i < a1Len; i++) {
				c1[i] = a1[i] + b1[i];
//				System.out.println(c1[i]);
			}
		}

		for (int c : c1) {
			System.out.println(c);
		}

	}

}
