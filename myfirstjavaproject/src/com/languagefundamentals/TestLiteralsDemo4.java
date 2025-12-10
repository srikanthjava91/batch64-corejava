package com.languagefundamentals;

public class TestLiteralsDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		// Range of char ..? 0 to 65535
		char c = 65; // ASCII code
		System.out.println(c);

		char c1 = 'Z'; // single quote character
		System.out.println(c1);

		char c2 = '@'; // single special character
		System.out.println(c2);

		char c3 = '\u0022'; // uni-code value
		System.out.println(c3);

		char c4 = 'A';
		System.out.println((int) c4);
	}
}
