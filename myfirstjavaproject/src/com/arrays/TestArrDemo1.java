package com.arrays;

//Q) WAP to display elements using array .? 
public class TestArrDemo1 {

	public static void main(String[] args) {

//		int a;
//		System.out.println(a); //The local variable a may not have been initialized

		// Declaration
		int[] numbers;

		// Variable must provide either dimension expressions or an array initializer.
//		numbers = new int[];
		// Creation
		numbers = new int[10];// n=10 index 0 to 9 (n-1)

		// Initialization
		numbers[0] = 101;
		numbers[1] = 102;
		numbers[2] = 103;
		numbers[3] = 104;
		numbers[4] = 105;

		// Representation --> for loop or for each loop
//		System.out.println(numbers[0]);
//		System.out.println(numbers[1]);
//		System.out.println(numbers[2]);
//		System.out.println(numbers[3]);
//		System.out.println(numbers[4]);

		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]);
		}
	}
}
