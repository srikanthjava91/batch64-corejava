package com.oops.abstraction;

public interface Animal {

	// by default interface variable are public static final
	String ORG_NAME = "Vcube";

	public static void main(String[] args) {
		System.out.println("main method started !");
	}

	// private method introduced from 1.9 to provide re-usability for default
	// methods.
	// And to avoid duplication in default methods.
	// private methods we cannot override.
	private void hello() {
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
	}

	public abstract String sound();

	public abstract void walk();

	void eat();

	// static methods were introduced to provide constant behavior in all classes.
	// static methods we cannot override.
	// static methods we can call only by using interface name.
	static void breath() {
		System.out.println("Ofcourse, all animals must breath !!");
	}

	// default methods introduced to achieve Back-ward compatibility
	// Even though we have changes in interface, implemented classes no need to
	// change any implementations.
//	default methods yes, we can override.
//	/Default methods are allowed only in interfaces.
	default void sleep() {
		System.out.println("Any animal ca sleep !");
		hello();
	}

	default void run() {
		System.out.println("Almost, all animals can run ! ");
		hello();
	}

}
