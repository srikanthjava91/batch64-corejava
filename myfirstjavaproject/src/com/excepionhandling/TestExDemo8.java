package com.excepionhandling;

import java.util.Scanner;

public class TestExDemo8 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("in try ");
			System.out.println(10 / 0);
		} catch (Exception e) {
			System.err.println("in catch");
		} finally {
			sc.close();
			System.out.println("in finally");
		}
		System.out.println("main method ended ");
	}
}
