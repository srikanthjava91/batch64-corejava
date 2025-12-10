package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		System.out.println("Welcome to Vcube Matrimonial app ");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name : ");
		String name = sc.next();

		System.out.println("Enter your salary info ");
		double salary = sc.nextDouble();

		System.out.println("Enter your assets info ");
		double assets = sc.nextDouble();

		if (salary >= 1500000.00 || assets >= 50000000.00) {
			System.out.println("We are good to go and will get more info : ");
			System.out.println("Enter your age : ");
			int age = sc.nextInt();
			if (age <= 28 && age >= 26) {
				System.out.println("Okay !! Can you please enter your weight and Height");
				float height = sc.nextFloat();

				System.out.println("Enter weight : ");
				double weight = sc.nextDouble();

				if (height >= 5.7 && height <= 6.2) {
					System.out.println("We will think about it !!");

					if (weight <= 68 && weight >= 60) {
						System.out.println("Okay !!");
						System.out.println("Do you have sibilings ..? ");
						boolean sibStatus = sc.nextBoolean();

						if (!sibStatus) {
							System.out.println("Congratulations !! your profile is shortlisted will come back soon  ");
						} else {
							System.out.println("OMG !! You can leave for the day !!");
						}

					} else {
						System.out.println("Lets join in in Gym !!");
					}

				} else {
					System.out.println("Height is not matching !");
				}

			} else {
				System.out.println("Sorry !! your age is not matching with our profile !!");
			}

		} else {
			System.out.println("Sorry !! you can leave for the day !!");
		}

	}

}
