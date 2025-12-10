package com.logicalstatements;

//WAP to calculate values based on the action which we given from console.?
import java.util.Scanner;

public class TestLSDemo8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";

		do {
			System.out.println("Enter a number : ");
			int a = sc.nextInt();

			System.out.println("Enter b number : ");
			int b = sc.nextInt();

			System.out.println("Enter a Symbol to do calcultaion like + - * / %: ");
			String symb = sc.next();

			switch (symb) {
			case "+", "add" -> System.out.println(a + b);
			case "-", "sub" -> System.out.println(a - b);
			case "*", "mul" -> System.out.println(a * b);
			case "%", "mod" -> System.out.println(a % b);
			case "/", "div" -> System.out.println(a / b);
			default -> System.out.println("In valid symbol to proceed : ");
			}
			System.out.println("Do you want to continue ..? Click Y fo Yes N for NO!");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));

	}

}
