package com.excepionhandling;

public class TestExDemo11 {

	// finally is dominating return..
	// is there any chance to stop finally block ..?Yes : System.exit(0);
	public static void main(String[] args) {
		System.out.println("main method started ");

		try {
			System.out.println("in try ");
			// The argument serves as a status code.
//			By convention, a nonzero status code indicates abnormal termination.
			System.exit(0);
			return;
		} catch (Exception e) {
			System.err.println("in catch ");
		} finally {
			System.out.println("in finally !");
		}

		System.out.println("main method ended ");

	}
}
