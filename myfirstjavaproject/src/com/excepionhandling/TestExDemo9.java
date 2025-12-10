package com.excepionhandling;

import java.util.Scanner;

public class TestExDemo9 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("in try ");
			System.out.println(10 / 0);
		} catch (Exception a) {
			System.err.println("in catch");
		} finally {
			sc.close();
		}
		System.out.println("in finally !");
		System.out.println("main method ended !");
	}

}
