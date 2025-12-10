package com.arrays;

public class TestArrDemo11 {

	public static void main(String[] args) {

		int[][] numbers = new int[3][3];// 0 1 2 --> 0 1 2

		System.out.println(numbers.length);// 3
		System.out.println(numbers[0].length);// 3
		System.out.println(numbers[1].length);// 3
		System.out.println(numbers[2].length);// 3

		numbers[0][0] = 10;
		numbers[1][1] = 100;
		numbers[2][2] = 1000;

		for (int[] number1 : numbers) {
			for (int number : number1) {
				System.out.print(number + " | ");
			}
			System.out.println();
		}

//		for (int i = 0; i < numbers.length; i++) {
//			for (int j = 0; j < numbers[i].length; j++) {
//				System.out.print(numbers[i][j] + " ");
//			}
//			System.out.println();
//		}
	}
}
