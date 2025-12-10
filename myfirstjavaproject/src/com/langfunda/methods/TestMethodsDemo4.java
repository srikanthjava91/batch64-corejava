package com.langfunda.methods;

import java.util.Scanner;

//WAP to print all the details about the student with methods.
public class TestMethodsDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("Displaying Student Details : ");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter you Student ID : ");
		int id = sc.nextInt();

		System.out.println("Enter your full name : ");
		sc.nextLine();
		String fullName = sc.nextLine();

		System.out.println("Enter your City name : ");
		String cityName = sc.next();

		System.out.println("Enter you gender ");
		char gen = sc.next().charAt(0);

		System.out.println("Enter your height and weight ");
		float height = sc.nextFloat();
		double weight = sc.nextDouble();

		
		displayStudentId(id);
		getFullName(fullName);
		getCityName(cityName);
		displayGenderInfo(gen);
		getHeightAndWeight(height, weight);

		sc.close();
		System.out.println("main method ended");
	}

	static void getHeightAndWeight(float h, double w) {
		System.out.println("Student height is : " + h);
		System.out.println("Student Weight is :" + w);
	}

	static void displayGenderInfo(char gen) {
		System.out.println("Gender : " + gen);
	}

	static void getCityName(String cName) {
		System.out.println("City name:" + cName);
	}

	static void getFullName(String name) {
		System.out.println("Student Name :" + name);
	}

	static void displayStudentId(int studentId) {
		System.out.println("Student ID : " + studentId);
	}

}
