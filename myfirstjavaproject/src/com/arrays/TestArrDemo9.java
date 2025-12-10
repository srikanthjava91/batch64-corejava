package com.arrays;

import java.util.Scanner;

public class TestArrDemo9 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size of an array : ");
		int size = sc.nextInt();// 5

		// Creating an array with empty values
		String[] names = new String[size];// 0 1 2 3 4

		sc.nextLine();
		System.out.println("Read the elements from a console : ");
		for (int i = 0; i < size; i++) {
			names[i] = sc.nextLine();// Chaitanya Asif Srinath Vivek Vijay
		}

		System.out.println("Represent the elements : ");
		for (int i = 0; i < size; i++) {

			if (names[i].startsWith("s") | names[i].endsWith("h") | names[i].toLowerCase().contains("a")) {
				System.out.print(names[i] + " | ");
			}

		}
	}
}
