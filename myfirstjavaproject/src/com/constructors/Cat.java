package com.constructors;

class Animal {
	String name;
	String color;
	
	Animal(){
		this("tom","white");
		System.out.println("no arg constructor from Animal !");
	}
	
	Animal(String name, String color){
		System.out.println("Two arg constructor from Animal !");
		this.name = name;
		this.color = color;
	}

	public static void main(String[] args) {
		System.out.println("main method from Animal");
	}
}

public class Cat extends Animal {
	
	Cat(){
		super();
//		super("james","black");//Constructor call must be the first statement in a constructor
		System.out.println("no arg constructor from Cat !");
	}

	public static void main(String[] args) {
		System.out.println("main method from Cat");
		
		Cat c = new Cat();
		System.out.println(c.name);
		System.out.println(c.color);

	}
}
