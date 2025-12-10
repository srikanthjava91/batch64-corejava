package com.excepionhandling;

public class TestExDemo2 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		try {
			System.out.println("in try !!");
//			System.out.println(10/0);//AE
//			System.out.println(10.5 / 0);
//			System.out.println(0 / 0);
			System.out.println(0.0 / 0.0);// NAN
		} catch (Exception e) {
			System.err.println("in catch ");
		}
		System.out.println("main method ended ");
	}
}
