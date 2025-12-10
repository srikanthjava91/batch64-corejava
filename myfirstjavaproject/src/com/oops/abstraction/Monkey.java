package com.oops.abstraction;

public class Monkey implements Animal {

	@Override
	public String sound() {
		return "kichc kich kich !!";
	}

	@Override
	public void walk() {
		System.out.println("Monkey can walk and also Jumps !!");
	}

	@Override
	public void eat() {
		System.out.println("Monkey can eat Bananan's !");
	}

	@Override
	public void run() {
		System.out.println("Monkey can run and also Jumps like anything !");
	}

}
