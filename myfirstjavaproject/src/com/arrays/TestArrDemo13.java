package com.arrays;

public class TestArrDemo13 {

	public static void main(String[] args) {

		String[][] names = { { "Sachin", "Dhoni", "Virat" }, { "Rohit", "Gill", "Jadeja" }, { "Rahul" } };

		for (int i = 0; i < names.length; i++) {
			for (int j = 0; j < names[i].length; j++) {
				System.out.print(names[i][j] + " ");
			}
			System.out.println();
		}

//				for (String[] name1 : names) {
//			for (String name : name1) {
//				System.out.print(name + " : ");
//			}
//			System.out.println();
//		}
	}
}
