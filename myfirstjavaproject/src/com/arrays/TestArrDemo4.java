package com.arrays;

//WAP to find min & max element from a given array ..? 
public class TestArrDemo4 {

	public static void main(String[] args) {
		int[] marks = { 64, 65, 85, 48, 75, 60 };
		int min = marks[0];// 64
		int max = marks[0];// 64

		for (int i = 0; i < marks.length; i++) {

			if (marks[i] < min) {
				min = marks[i];
			} else if (marks[i] > max) {
				max = marks[i];
			}
		}

//		for (int m : marks) {
//			if (m < min) {
//				min = m;
//			} else if (m > max) {
//				max = m;
//			}
//		}

		System.out.println("minimum number from a Array : " + min);
		System.out.println("Maximum number from a Array : " + max);
	}
}
