package com.javaintro;

public class TestDemo5 {

	public static void main(String[] args) throws ClassNotFoundException {

		System.out.println("Hello Demo5");
		System.out.println(Class.forName("com.javaintro.TestDemo1"));
		System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));
		
		System.out.println("Driver class loaded !!");
	}

}
