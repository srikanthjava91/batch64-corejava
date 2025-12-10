package com.constructors;

class Dog {
	String name = "puppy";
	
	Dog(){
		System.out.println("No arg constructor !");
	}
}

public class TestDemo1 {

	String s = "Srikanth";
	Dog d = new Dog();

	public static void main(String[] args) {

		TestDemo1 t1 = new TestDemo1();
		System.out.println(t1.d.name);
	}

}
