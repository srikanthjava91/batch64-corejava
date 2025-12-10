package com.arrays;

//Selection Sorting 
public class TestArrDemo15 {

	public static void main(String[] args) {

		int[] arr = { 4, 3, 1, 2 };
		int temp = 0;

		for (int i = 0; i < arr.length; i++) {
			int min = i;// 0 1 5
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[min]) {
					min = j;
				}
			}

			temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;

		}

		for (int a : arr) {
			System.out.print(a + " ");
		}

	}
}
