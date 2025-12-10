package com.excepionhandling;

public class TestExDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		String s = "Srikanth";
		System.out.println(s.length());// 8

		String s1 = "null";
		System.out.println(s1.length());// 4

		try {
			String s2 = null;
			System.out.println(s2.length());// null dot anything is NPE
//			No exception of type Object can be thrown; 
//			an exception type must be a subclass of Throwable
		} catch (NullPointerException e) {
//			e.printStackTrace();
//			System.err.println(e.getMessage());
//			System.err.println(e.toString());
			System.err.println(e);
		}

		System.out.println("Hello");
		System.out.println("main method ended !");
	}
}
