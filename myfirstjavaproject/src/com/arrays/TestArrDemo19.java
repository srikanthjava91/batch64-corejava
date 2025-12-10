package com.arrays;

public class TestArrDemo19 {

	public static void main(String[] args) {
		int[][][] arr = { { { 10, 20, 30 },{ 10, 20, 30 } },
						{ { 10, 20, 30 },{ 10, 20, 30 } },
						{ { 10, 20, 30 },{ 10, 20, 30 }  } };
		System.out.println(arr.length);// 1
		System.out.println(arr[0].length);// 1
		System.out.println(arr[0][0].length);// 3

		for (int[][] n2 : arr) {
			for (int[] n1 : n2) {
				for (int n : n1) {
					System.out.print(n + " ");
				}
				System.out.println();
			}
			System.out.println();
		}

	}
}
