package com.langfunda.methods;

import java.util.Scanner;

public class TestMethodsDemo8 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started !");

		TestMethodsDemo8 t1 = new TestMethodsDemo8();

		// calling static method
		hello();

		// calling static method with args

		System.out.println("Enter batch number: ");
		String batchNo = sc.next();
		hello(batchNo);

		int bCount = batchCount();
		System.out.println("Batch count : " + bCount);

		System.out.println("Enter Paymen Clread count : ");
		int cCount = sc.nextInt();
		int fDue = feeDue(bCount, cCount);
		System.out.println("this much count of students not yet paid 1st installments : " + fDue);

		System.out.println("main method ended !!");
	}

	// this functionality will print only hello
	static void hello() {
		System.out.println("Hello Guys, Good afternoon !! Have a nice Weekend");
	}

	// this functionality will print Hello only for Specific batch you mentioned
	static void hello(String bno) {
		System.out.println("Hello " + bno + " Enjoy the weekend !!");
	}

	static int batchCount() {
		int bc = 0;
		System.out.println("Enter Batch Count : ");
		bc = sc.nextInt();
		return bc;
	}

	static int feeDue(int totalCount, int clreadCount) {
		int dueStudents = 0;
		dueStudents = totalCount - clreadCount;
		return dueStudents;
	}

}
