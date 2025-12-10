package com.languagefundamentals;

import static java.lang.System.out;
import static java.lang.System.err;

public class TestMainDemo1 {
	
	static String name = "Srikanth";

	// any java program, method signature should not be same.

	// Mehod signature = method name + arguments
	public static void main() {
		System.out.println("Hello main");
	}

	synchronized strictfp final static public void main(String[] args) {
		
		out.println(TestMainDemo1.name.length());//8

		out.println("main method started !");
		out.println(100);
		out.println(100876545678L);
		out.println('A');
		out.println(true);
		out.println(5687.78564F);
		err.println(5687.78564D);

		for (String arg : args) {
			System.out.println(arg);
		}
	}
}
