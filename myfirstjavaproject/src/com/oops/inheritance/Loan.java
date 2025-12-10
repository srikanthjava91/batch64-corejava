package com.oops.inheritance;

import java.util.Scanner;

public interface Loan {

	double getSalaryInfo();

	String getAddressInfo();

	Number getLoanROI() throws Exception;

	int getCibilSore();

	int getCustomerAge();

	public default boolean getAadharAndPanDetails() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your Aadhar Number: ");
		String aadhar = sc.nextLine();

		// Aadhar should be exactly 12 digits
		if (!aadhar.matches("\\d{12}")) {
			System.out.println("❌ Invalid Aadhar Number! It must contain exactly 12 digits.");
			return false;
		}

		System.out.println("Enter your PAN Number: ");
		String pan = sc.nextLine();

		// PAN format: 5 letters + 4 digits + 1 letter (e.g. ABCDE1234F)
		if (!pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
			System.out.println("❌ Invalid PAN Number! Format should be like ABCDE1234F.");
			return false;
		}

		System.out.println("✅ Aadhar and PAN details are valid!");
		return true;
	}

}
