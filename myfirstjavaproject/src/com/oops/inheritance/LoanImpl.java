package com.oops.inheritance;

import java.io.IOException;
import java.util.Scanner;

//Super or Base or Parent
public class LoanImpl implements Loan {

	final static String BANK_NAME = "Vcube Bank";
	String address = "Hyderabad";
	Scanner sc = new Scanner(System.in);

	@Override
	public double getSalaryInfo() {
		System.out.println("Enter your salary : ");
		double salary = sc.nextDouble();
		return salary;
	}

	@Override
	public String getAddressInfo() {
		String address = "";
		sc.nextLine();
		System.out.println("Enter flat number : ");
		String flatno = sc.nextLine();

		System.out.println("Enter plot deatils : ");
		String plot = sc.nextLine();

		System.out.println(" Enter Street name : ");
		String street = sc.nextLine();

		System.out.println(" Enter City name : ");
		String city = sc.nextLine();

		System.out.println(" Enter pincode name : ");
		long pin = sc.nextLong();

		address = "Flat NO :" + flatno + " Plot Name " + plot + " Street : " + street + " City : " + city
				+ " PINCODE : " + pin;

		return address;
	}

	static String welcome() {
		return "Welcome to Java world ";
	}

	private Object hello() {
		return "hello";
	}

	@Override
	public Number getLoanROI() throws Exception {
		double roi = 7.5;
		return roi;
	}

	@Override
	public int getCibilSore() {
		System.out.println("Enter your cibil score ");
		int cibil = sc.nextInt();
		return cibil;
	}

	@Override
	public int getCustomerAge() {
		System.out.println("Enter your age");
		int age = sc.nextInt();
		return age;
	}

}
