package com.constructors;

import java.util.Scanner;

// Note: If a class does not contain any constructors, 
// Java compiler will create a default constructor.
// If we declare any constructor, Java compiler will NOT create a default one.
//
// Q) If Java provides a default constructor, why do we still need a no-arg constructor?
// A) Because in no-arg constructor, developer can provide their own default values.
// in a program, if we have parameterized constructor but still 
//if we want to create object with empty values then we must need to create a no-arg constructor, 
//because java compiler will not create a default constructor.

public class Car {

	String model;
	String brand;
	double price;
	String color;

	// No-arg constructor (developer-defined default values)
	Car() {
		System.out.println("No-arg constructor called");
		model = "Unknown";
		brand = "Unknown";
		price = 0.0;
		color = "Unknown";
	}

	// Parameterized constructor
	Car(String model, String brand, double price, String color) {
		System.out.println("Parameterized constructor called");
		this.model = model;
		this.brand = brand;
		this.price = price;
		this.color = color;
	}

	// Method to display car details
	void showDetails() {
		System.out.println("Model: " + model);
		System.out.println("Brand: " + brand);
		System.out.println("Price: " + price);
		System.out.println("Color: " + color);
		System.out.println("---------------------------");
	}

	public static void main(String[] args) {
		System.out.println("Main method started!");

		// ❌ Wrong: The constructor Scanner() is undefined
		// Scanner sc = new Scanner();
		// ✅ Correct:
		Scanner sc = new Scanner(System.in);

		// Using no-arg constructor
		Car c = new Car();
		c.showDetails();

		// Using parameterized constructor
		Car c1 = new Car("Sonet", "Kia", 1200000.00, "Red");
		c1.showDetails();

		System.out.println("Main method ended!");
		sc.close();
	}
}
