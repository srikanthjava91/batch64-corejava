package com.oops.abstraction;

public class Cat implements Animal {

	@Override
	public String sound() {
		return "Meow meow !!";
	}

	@Override
	public void walk() {
		System.out.println("Cat walk came from cat only !!");
	}

	@Override
	public void eat() {
		System.out.println("Cat can eat rat and also drink milk !");
	}

}
