package com.oops.abstraction;

public class TestAnimal {

	public static void main(String[] args) {
		System.out.println("main method strated !");
		// Cannot instantiate the type Animal
//		Animal a = new Animal();

		System.out.println("******Dog Object info ******");
		Animal d = new Dog();
		System.out.println(d.sound());
		d.walk();
		d.eat();
		d.sleep();
		System.out.println(d.ORG_NAME);

		// This static method of interface Animal can only be accessed as Animal.breath
		Animal.breath();

		System.out.println("**********Cat info ");
		Animal c = new Cat();
		System.out.println(c.sound());
		c.eat();
		c.walk();
		c.sleep();

		System.out.println("******* Monkey Info ");
		Animal m = new Monkey();
		System.out.println(m.sound());
		m.eat();
		m.walk();
		m.run();
		m.sleep();

	}

}
