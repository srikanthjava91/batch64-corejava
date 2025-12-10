package com.arrays;

//Bubble Sorting 
public class TestArrDemo14 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		int[] arr = { 20, 30, 40, 50 };// 4
		int temp = 0;
		for (int i = 0; i < arr.length; i++) {
			boolean status = false;
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					status = true;
				}
			}
			if (!status) {
				break;
			}
		}

		for (int a : arr) {
			System.out.print(a + " ");
		}

	}
}
