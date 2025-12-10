package com.constructors;

public class Bike {
	String name;
	double price;

	Bike(String name, double price) {
		System.out.println("parameterized constructor called ");
		this.name = name;
		this.price = price;
	}

	public static void main(String[] args) {
		Bike b1 = new Bike("Fz-S", 200000.00);
		b1.display();

//		Bike b2 = new Bike();/The constructor Bike() is undefined
//		b2.display();
	}

	void display() {
		System.out.println("Name of the bike  : " + name);
		System.out.println("Price of the Bike : " + price);
	}
}
