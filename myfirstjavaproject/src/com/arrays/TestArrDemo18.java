package com.arrays;

//3D Arrays 
public class TestArrDemo18 {

	public static void main(String[] args) {

		int[][][] arr = new int[3][2][3]; // 0 1 2 --- 0 1 ---- 0 1
//		System.out.println(arr.length);// 3
//		System.out.println(arr[0].length);// 2
//		System.out.println(arr[0][0].length);// 2

		// 000 001
		// 010 011

		// 100 101
		// 110 111

		// 200 201
		// 210 211

		arr[0][0][0] = 100;
		arr[1][1][1] = 200;
		arr[2][1][1] = 300;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				for (int k = 0; k < arr[i][j].length; k++) {
					System.out.print(arr[i][j][k] + " ");
				}
				System.out.println();
			}
			System.out.println();
		}

//		for(int[][] n2:arr) {
//			for(int[] n1:n2) {
//				for(int n:n1) {
//					System.out.print(n + " ");
//				}
//				System.out.println();
//			}
//			System.out.println();
//		}

	}
}
