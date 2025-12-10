package com.logicalstatements;

import java.util.Scanner;

//WAP to find WeekDay based on the Day number.
public class TestLSDemo7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to Select Day");
		int n = sc.nextInt();

		switch (n) {
		case 1 -> {
			System.out.println("Sunday");
			System.out.println("Sunday is for Cricket ");
		}
		case 2 -> System.out.println("Monday");
		case 3 -> System.out.println("Tuesday");
		case 4 -> System.out.println("Wednesday");
		case 5 -> System.out.println("Thursday");
		case 6 -> System.out.println("Friday");
		case 7 -> {
			System.out.println("Saturday");
			System.out.println("Saturdays are special in Vcube, if youe come saturday you will get job erly");
		}
		default -> System.out.println("Invalid number you entered");

		}

	}

}
