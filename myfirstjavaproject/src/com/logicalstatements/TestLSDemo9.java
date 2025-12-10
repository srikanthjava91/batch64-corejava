package com.logicalstatements;

//Enter fruits info and vegetable 
import java.util.Scanner;

public class TestLSDemo9 {

	public static void main(String[] args) {

//		double height = 5.8F;
		// Cannot switch on a value of type double. Only convertible int values, strings
		// or enum variables are permitted
//		switch(height) {
//		
//		}

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter fruits info and vegetable info ");

		// Category information
		System.out.println("Enter a Category");
		String catg = sc.next();

		switch (catg) {

		case "frs" -> {
			System.out.println("Enter Item: ");
			String item = sc.next();
			switch (item) {
			case "orn" -> System.out.println("Orange and price is :" + 10.00);
			case "mng" -> System.out.println("Mango and price is :" + 50.00);
			case "bnn" -> System.out.println("Banana abd price is : " + 100.00);
			default -> System.out.println("Item is sold out : ");
			}

		}

		case "vgs" -> {
			System.out.println("Enter Item: ");
			String item = sc.next();
			switch (item) {
			case "tmt" -> System.out.println("Tomato and the price is : " + 60.00);
			case "ptt" -> System.out.println("Potato and the price is : " + 40.00);
			case "onn" -> System.out.println("Onion and the price is : " + 30.00);
			case "drms" -> System.out.println("DrumSticks and the price is : " + 10.00);
			default -> System.out.println("Item is sold out : ");

			}
		}
		}
	}
}
