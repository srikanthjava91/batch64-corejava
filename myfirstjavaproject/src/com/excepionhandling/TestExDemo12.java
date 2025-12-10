package com.excepionhandling;

public class TestExDemo12 {

	public static void main(String[] args) {
		System.out.println("main method strated");

		try {
			System.out.println("in try1 ");
			try {
				System.out.println("in try2 ");
				System.out.println(10 / 0);
			} catch (Exception e1) {
				System.out.println("in catch2 ");
				e1.printStackTrace();
			}
			System.out.println(10 / 0);
		} catch (Exception e) {
			try {
				System.out.println("in try3 ");
				System.out.println(10 / 0);
			} catch (Exception e1) {
				System.out.println("in catch3 ");
				e1.printStackTrace();
			}
			System.err.println("in catch1");
		} finally {
			try {
				System.out.println("in try4 ");
				System.out.println(10 / 0);
			} catch (Exception e1) {
				System.out.println("in catch4 ");
				e1.printStackTrace();
			}
			System.out.println("in finally1");
		}

		System.out.println("main method ended");
	}

}
