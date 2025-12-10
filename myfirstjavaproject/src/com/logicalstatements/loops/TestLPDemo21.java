package com.logicalstatements.loops;

public class TestLPDemo21 {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started !");

		int a = 10;

		do {
			System.out.println("do it !!");
			Thread.sleep(500);
			a++;

		} while (a < 18);

	}

}
