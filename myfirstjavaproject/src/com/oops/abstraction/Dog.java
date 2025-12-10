package com.oops.abstraction;

public class Dog implements Animal {
	
//	final static String name;

	@Override
	public String sound() {
		return "Bow Bow bow !!";
	}

	@Override
	public void sleep() {
		System.out.println("Dog mostly sleep at morning time !");
	}

	@Override
	public void run() {
		System.out.println("Dog runs fast..");
	}

	@Override
	public void eat() {
		System.out.println("Dog can eat meat !!");
	}

	@Override
	public void walk() {
		System.out.println("Dog can walk and also can run !!");
	}

}
