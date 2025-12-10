package com.javaintro;

public class TestDemo12 {
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called ");
	}

	public static void main(String[] args) {

		TestDemo12 t1 = new TestDemo12();
		TestDemo12 t2 = new TestDemo12();
		TestDemo12 t3 = new TestDemo12();
		TestDemo12 t4 = new TestDemo12();

		// Nullifying the Objects
//		t1 = null;
//		t2 = null;

		// Re-assigining the Objects
//		t4 = t3;
		
		System.gc();

		System.out.println(t1);
		System.out.println(t2);
		System.out.println(t3);
		System.out.println(t4);

	}

}
