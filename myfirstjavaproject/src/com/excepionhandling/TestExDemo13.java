package com.excepionhandling;

public class TestExDemo13 {

	public static void main(String[] args) {
		try {
			System.out.println("in try");
			throw new StackOverflowError();
		} catch (Exception e) {
			System.out.println("in catch");
		} finally {
			System.out.println("in finally");
		}
	}

}
