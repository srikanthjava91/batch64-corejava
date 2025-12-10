package com.oops;

public abstract class TestDemo3 {

	public static void main(String[] args) {
		System.out.println("main method from TestDemo3");
	}

	abstract void test1();

}

class TestDemo4 extends TestDemo3 {

	public static void main(String[] args) {
		System.out.println("main method from TestDemo4");
	}

	@Override
	void test1() {
		System.out.println("Hello test1 ");
	}
}

abstract class TestDemo5 extends TestDemo4{
	
	@Override
	abstract void test1();
}

