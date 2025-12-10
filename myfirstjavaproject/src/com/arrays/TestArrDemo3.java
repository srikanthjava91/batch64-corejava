package com.arrays;

//WAP to print sum of all the marks and avg of all the marks from 10th class using an array of elements : for loop ..?
public class TestArrDemo3 {

	public static void main(String[] args) {

		int[] marks = { 64, 65, 65, 48, 65, 60 };// 0 1 2 3 4 5
		System.out.println(marks);// address of the Object- [I@1dbd16a6

		double sum = 0;// 368
		double avg = 0;

//		for (int i = 0; i < marks.length; i++) {
//			sum += marks[i];
//		}

		// for each loop or enhanced for loop
		for (int m1 : marks) {
			sum += m1;
		}

		avg = sum / marks.length;

		System.out.println("sum of the marks : " + sum);
		System.out.println("Avg of the marks : " + avg);

//		int x = marks.hashCode();
//		int i = 0x1dbd16a6;
//		System.out.println(i);//498931366 - hashcode
//		System.out.println(x);

	}
}
