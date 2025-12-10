package com.logicalstatements;

import java.util.Scanner;

//WAP to find a Cricketer based on the Jersey Number..? 
public class TestLSDemo6 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Jersey NO : ");
		int jno = sc.nextInt();

		switch (jno) {

		case 7:
			System.out.println("Thala for a Reason : MSD ");
			System.out.println("Wicket Keeper");
			break;
		case 18:
			System.out.println("King KOhli : Virat ");
			System.out.println("1st Down Batsman");
			break;
		case 45:
			System.out.println("Hitman : Rohit Sharma");
			System.out.println("Best Opener");
			break;
		case 1:
			System.out.println("Classic : K L Rahul ");
			System.out.println("Cool Batsman");
			break;
		case 8:
			System.out.println("All Rounder : Jadeja");
			System.out.println("Great ALl Rounder ");
			break;
		case 77:
			System.out.println("The New Captian :  Shubman Gill");
			System.out.println("Next Sachin ");
			break;
		default:
			System.out.println("This Jersey number is not plyng this match ");

		}
	}
}
