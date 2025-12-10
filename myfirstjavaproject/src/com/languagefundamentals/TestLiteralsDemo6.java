package com.languagefundamentals;

public class TestLiteralsDemo6 {

	String s2 = null;
	static TestLiteralsDemo6 t = null;

	public static void main(String[] args) {

		String s = "Srikanth"; // String Literals--> SCP : String constant Pool
		String s1 = new String("Java");// String Object --> Heap memory
//		StringBuffer sb = "Srikanth";//Type mismatch: cannot convert from String to StringBuffer

		t = new TestLiteralsDemo6();
//		t.s2 = "Vcube";

		System.out.println(t.s2);

	}

}
