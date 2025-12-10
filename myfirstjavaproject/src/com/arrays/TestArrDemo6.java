package com.arrays;

public class TestArrDemo6 {

	public static void main(String[] args) {
		System.out.println("main method strated");
		int[] arr = { 10, 20, 30, 40, 50 };
		
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
	}
}
