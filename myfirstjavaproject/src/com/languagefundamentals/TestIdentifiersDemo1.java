package com.languagefundamentals;

public class TestIdentifiersDemo1 {

	int _student_Id1;
	String $student_Name;

	public static void main(String[] args) {
		System.out.println("main method started !");
		TestIdentifiersDemo1 t = new TestIdentifiersDemo1();

		System.out.println(t._student_Id1);
		System.out.println(t.$student_Name);
		t.method_1$();

		System.out.println("main method ended !");
	}

	void method_1$() {
		System.out.println("Hello method1 !");
	}

}
