package com.javaintro;

public class TestDemo7 {

//	// Native methods do not specify a body
//	native void method2();

	void method1() {
		System.out.println("hello method1");
	}

	public static void main(String[] args) {
		TestDemo7 t = new TestDemo7();
		t.method1();
		t.method1();
	
//		t.method2();
	}
}
