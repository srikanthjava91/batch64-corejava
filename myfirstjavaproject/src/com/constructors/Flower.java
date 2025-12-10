package com.constructors;

class Rose extends Flower {
	String name = "Rose";

	Rose(String name) {
		System.out.println("one arg constructor called ");
		this.name = name;
	}

	public static void main(String[] args) {
		System.out.println("main method started from Rose");
		Rose r = new Rose("Jasmine");
		r.show();
	}

	void show() {
		System.out.println(name);
	}
}

public class Flower {

	String name = "Lotus";

	Flower() {
		System.out.println("no arg constructor called from flower!");
	}

	Flower(String name) {
		System.out.println("parameterized constructor called !");
	}

	public static void main(String[] args) {
		System.out.println("main method started from Flower");
	}

}
