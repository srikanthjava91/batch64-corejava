package com.langfunda.methods;

import java.util.Scanner;

public class TestMethodsDemo3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a age");
		int a = sc.nextInt();

		System.out.println("Enter name");
		String name = sc.next();

		TestMethodsDemo3 t = new TestMethodsDemo3();
		t.getAge(a);
		t.getName(name);

	}

	void getName(String name) {
		System.out.println("Student name : " + name);
	}

	void getAge(int age) {
		System.out.println("Student Age : " + age);
	}

}
