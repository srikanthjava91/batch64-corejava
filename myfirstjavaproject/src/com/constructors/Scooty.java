package com.constructors;

class Vehicle {
	int id;
	String model;
	String color;

	public Vehicle() {
//		this(1,"ACTIVA","White");
		System.out.println("no arg constructor from vehicle !");
	}

	public Vehicle(int id, String model, String color) {
		this.id = id;
		this.model = model;
		this.color = color;
	}

	public static void main(String[] args) {
		System.out.println("main method started from Vehicle ");
	}
}

public class Scooty extends Vehicle {

	public Scooty() {
		super();
		System.out.println("no arg constructor from Scooty !");
	}

	public static void main(String[] args) {
		System.out.println("main method started from Scooty ");

		Scooty s = new Scooty();
		System.out.println(s.id);
		System.out.println(s.model);
		System.out.println(s.color);

	}

}
