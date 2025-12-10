package com.fileio;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class TestFileDemo7 {

	public static void main(String[] args) throws FileNotFoundException {
		System.out.println("main method started ");
		PrintWriter pw = new PrintWriter("C:\\Users\\srknt\\Srikanth Java\\test\\vcube3.txt");

		pw.println('A');
		pw.println(65);
		pw.println(false);
		pw.println("Hello");
		pw.println(56.677);
		pw.println(65.876F);
		pw.flush();

		pw.close();
		System.out.println("main method ended !");

	}

}
