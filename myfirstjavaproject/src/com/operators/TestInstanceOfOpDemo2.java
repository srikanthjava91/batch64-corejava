package com.operators;

class Animal {

}

class Dog extends Animal {

}

public class TestInstanceOfOpDemo2 {

	public static void main(String[] args) {
		System.out.println("main methpd started ");

		Dog d = new Dog();
		Animal a = new Animal();

		System.out.println(d instanceof Dog);
		System.out.println(d instanceof Animal);
		System.out.println(d instanceof Object);

		System.out.println(a instanceof Animal);
		System.out.println(a instanceof Object);

		System.out.println(a instanceof Dog);

	}
}
