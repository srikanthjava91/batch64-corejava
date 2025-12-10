package com.arrays;

//WAP to print collections of names using arrays..?
//Q) The max number we can store it in Arrays are int max number : 2147483647
public class TestArrDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		// The literal 2147483648 of type int is out of range
//		String[] names = new String[2147483648];

//		Exception in thread "main" java.lang.OutOfMemoryError: Requested array size exceeds VM limit
//		at com.arrays.TestArrDemo2.main(TestArrDemo2.java:12)
//		String[] names = new String[2147483647];

		String[] names = new String[5];// 0 to 4

		names[0] = "Richa";
		names[1] = "smriti";
		names[2] = "Deepti";
		names[3] = "Sri charani";
		names[4] = "Shafali";

		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i]);
		}

	}
}
