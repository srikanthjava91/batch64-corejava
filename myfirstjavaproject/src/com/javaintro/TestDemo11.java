package com.javaintro;

public class TestDemo11 {

	protected void finalize() {
		System.out.println("finalize method called !");
	}

	public static void main(String[] args) {

//		/com.javaintro.TestDemo11@372f7a8d
		TestDemo11 t = new TestDemo11();

		// com.javaintro.TestDemo11@2f92e0f4
		TestDemo11 t1 = new TestDemo11();
		t = null;
		t1 = null;

		System.gc();

		System.out.println(t);
		System.out.println(t1);

	}

}
