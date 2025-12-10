package com.excepionhandling;

import java.util.Scanner;

public class TestExDemo10 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("in try !");
			int a = 100 / 0;
			System.out.println(a);// 50

			String s = "Srikanth";
			System.out.println(s.charAt(a));// i

			System.out.println("Enter a number: ");
			int b = sc.nextInt();
			System.out.println(b);

			System.out.println("Hello try ");
		} catch (ArithmeticException | NullPointerException | StringIndexOutOfBoundsException e) {
			System.err.println(e.toString());
		} finally {
			System.out.println("Hello finally !");
		}

//		catch (ArithmeticException e) {
//			System.err.println("In catch of AE");
//		} catch (NullPointerException ne) {
//			System.err.println("In catch of NE");
//		} catch (Exception e) {
//			System.err.println("In catch of Ex ");
//			System.err.println(e.toString());
//
//		} finally {
//			System.out.println("Hello finally !");
//		}

		System.out.println("main method ended ");

	}

}
