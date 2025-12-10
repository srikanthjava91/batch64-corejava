package com.oops.inheritance;

class Test1 {
	void method1() {
		System.out.println("method1 called ");
	}

	void method2() {
		System.out.println("method2 called ");
	}

}

class Test2 extends Test1 {

	@Override
	void method1() {
		System.out.println("method1 called from test2");
	}

}

class Test3 extends Test1 {
	@Override
	void method1() {
		System.out.println("method1 called from test3");
	}
}

//class Test4 extends Test3, Test2 {
//	
//	Test4(){
//		
//	}
//
//}

public class TestInDemo4 {

	public static void main(String[] args) {
		Test2 t2 = new Test2();
		t2.method1();
		t2.method2();

		Test3 t3 = new Test3();
		t3.method1();
		t3.method2();

//		Test4 t4 = new Test4();
	}

}
