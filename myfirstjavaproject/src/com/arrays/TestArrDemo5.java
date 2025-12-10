package com.arrays;

import java.util.Scanner;

public class TestArrDemo5 {

	public static void main(String[] args) {
		System.out.println("main method strated !");
		Scanner sc = new Scanner(System.in);

		// Reading the array size from console
		System.out.println("Enter a array size !");
		int size = sc.nextInt();// 5

		int[] arr = new int[size];// 0 1 2 3 4

		// Reading the elements from console
		System.out.println("Reading the elements from console ");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();// 6 7 8 9 10 11
		}

		// Representing the array with prime number elements
		System.out.println("Representing the array elements");
		for (int a : arr) {
			boolean primeCheck = true;

			if (a <= 1) {
				primeCheck = false;
			}

			for (int i = 2; i < a; i++) {
				if (a % i == 0) {
					primeCheck = false;
					break;
				}
			}

			if (primeCheck) {
				System.out.print(a + " ");
			}
		}
	}
}
