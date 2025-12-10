package com.oops.inheritance;

public class TestInDemo1 extends Object implements Cloneable {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called !!");
	}

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Object obj = new Object();

		TestInDemo1 t1 = new TestInDemo1();
		System.out.println(t1);

		TestInDemo1 t2 = new TestInDemo1();
//		t2 = null;

		// Unhandled exception type CloneNotSupportedException
		TestInDemo1 t3 = (TestInDemo1) t1.clone();
		System.out.println(t3);

		// Returns the runtime class of this Object.
		System.out.println(t3.getClass());

		System.gc();
		System.out.println(t1.equals(t2));
		System.out.println(t3.equals(t1));

	}

}
