package com.langfunda.methods;

import java.util.Scanner;

//with return type + no arguments.
public class TestMethodsDemo5 {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("main method started ");
		
		double salary = getEmployeeSalary();
		double bonus = getEmployeeBonus();
		
		System.out.println("Total Salary : " + (salary + bonus));
		
		System.out.println("main medthod ended");
	}
	
	static double getEmployeeBonus(){
		System.out.println("Can you please enter your bonus");
		double bonus = sc.nextDouble();
		
		return bonus;
	}
	
	static double getEmployeeSalary(){
		System.out.println("Can you please enter your salary : ");
		double salary = sc.nextDouble();
		return salary;
	}
	
	

}
