package com.excepionhandling;

public class TestExDemo5 {

	public static void main(String[] args) {

		System.out.println("main method strated ");

		String s1 = "Srikanth";
		System.out.println(s1.charAt(5));// n

//		String s2 = null;
//		System.out.println(s2.charAt(0));// NPE

		try {
			System.out.println("In try ");
			String s3 = "Srikanthjava";
			System.out.println(s3.charAt(15));///
		} catch (StringIndexOutOfBoundsException se) {
			System.err.println("In catch ******************");
			se.printStackTrace();
			System.err.println(se.getMessage());
		}

		System.out.println("main method ended !");

	}

}
