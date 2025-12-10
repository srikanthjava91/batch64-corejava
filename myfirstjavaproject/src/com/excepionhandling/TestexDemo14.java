package com.excepionhandling;

import java.io.File;
import java.io.IOException;

public class TestexDemo14 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth.txt");

		try {
			f.createNewFile();////Unhandled exception type IOException
		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println("Hello !!");
		System.out.println("Hello !!");
		System.out.println("Hello !!");
		System.out.println("main method end !");
	}

}
