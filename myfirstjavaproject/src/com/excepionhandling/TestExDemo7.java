package com.excepionhandling;

class TestA {
	int a = 10;

}

class TestB extends TestA {
	int b = 20;
}

public class TestExDemo7 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		TestA a = new TestA();
		System.out.println(a.a);

		TestB b = new TestB();
		System.out.println(b.b);
		System.out.println(b.a);

		try {
			TestB b1 = (TestB) new TestA();
			System.out.println(b1.b);
		} catch (Exception e) {
			System.err.println(e);
		}
		System.out.println("main method ended ");
	}

}
