package com.oops.inheritance;

import java.io.IOException;

//Sub or Derived or Child 
public class HouseLoan extends LoanImpl {

	void getHomeLoanDocmentInfo() {
		System.out.println("Home Loan Documents have submitted successfully !");
	}

	// If we want to achieve method overriding we must need to follow below 8 rules.
//	1) Method signature must be same.
//	Note: method signature = method name + arguments but not return type.

//	2) Method return type must be same until 1.5 version.
//	In Java, after 1.5 onwards introduced co-varient return types.
//	Even though after 1.5, 
//		- If the parent class method is returning primitive data type, 
//		  child class method must return same primitive data type.
//		- If the Parent class method is returning Object data type, 
//		  child class method can  return same return type or 
//		  it's child type is the concept called co-varient return type.

//	ex: Number -->Number or Double or Integer or Float 
//	ex: String --> String 
//	ex: Object --> Object or String or any class 

//	3) Method scope should not reduced. (public > protected > default > private) 
//		P --> public 	--> C -- public
//	    P --> protected --> C -- protected or public 
//	    P --> default   --> C -- default or protected or public 
//		P --> private 	--> we cannot override.

//	4) private methods, we cannot override, because 
//	the scope of private is within the class only.

//	Note : If the parent class have private method, 
//	the same private method if we written in the child class 
//	will not give a Compile-time error until we use @Override.
//	@Override is a Optional Annotation for Overriding.

//	5)  We cannot override static methods, 
//	But, we can consider this process is "method hiding" but not overriding. 

//	Note : The method welcome() of type HouseLoan must override or 
//	implement a supertype method

//	6) final methods we cannot override from Parent to child.
//	CE : Cannot override the final method from LoanImpl.

//	Exception Handling Related 
//	7) If the Parent class method throws any Exception, 
//	the class method no need to throws the Exception, 
//	But if the child class method throws any Exception, 
//	the Parent class must throws same Exception or it's Parent Exception 

//	abstraction related 
//	Whenever the parent class is abstract and which contains abstract methods means, 
//	the class must override abstract methods from Parent abstract class.
//	That implemented method can we override 
//	it in child class as abstract method if the child class is abstract ..? 

//	@Override
	static String welcome() {
		return "Welcome to Vcube Java world ";
	}

	private Object hello() {
		return "Hi";
	}

	@Override
	public Double getLoanROI() throws IOException {
		double roi = 8.5;
		return roi;
	}

	public static void main(String[] args) throws IOException {
		System.out.println("Welcome Vcube Home Loan Banking");
		HouseLoan hl = new HouseLoan();
		System.out.println("Your Loan ROI is : " + hl.getLoanROI());

		double sal = hl.getSalaryInfo();
		int cs = hl.getCibilSore();
		int age = hl.getCustomerAge();

		if (sal >= 500000.00 && cs >= 700 && age >= 25 && hl.getAadharAndPanDetails()) {
			System.out.println("Herty Congrtulations, You loan got approved !!");
			System.out.println("Your Loan ROI is : " + hl.getLoanROI());
			System.out.println("Can you hlease confirm address details : ");

			String address = hl.getAddressInfo();
			System.out.println("Address of the Customer : " + address);
			hl.getHomeLoanDocmentInfo();
		} else {
			System.out.println("Sorry ");
		}
	}

}
