package com.logicalstatements.loops;

//WAP to print 10 to 0 numbers using for loop ..? 
//WAP to print only odd numbers 
public class TestLPDemo2 {

	public static void main(String[] args) {

		for (int i = 10; i >= 0; i--) {
			if (i % 2 != 0) {
				System.out.print(i + " ");// 10 9 8 7 6 5 4 3 2 1 0
			}
		}
	}
}
