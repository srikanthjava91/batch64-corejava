package com.logicalstatements.loops;

public class TestLPDemo13 {

	public static void main(String[] args) throws InterruptedException {
		int a = 5;
		while (10 > a) {
			System.out.println("Hello");
			Thread.sleep(500);
			a++;
		}
	}
}
