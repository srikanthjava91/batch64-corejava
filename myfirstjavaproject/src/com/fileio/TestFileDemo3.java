package com.fileio;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TestFileDemo3 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started ");

//		FileWriter fw = new FileWriter("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth10.txt");

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\vcube.txt");
		FileWriter fw = new FileWriter(f);

		// Writes a single character.
		fw.write(65);
		fw.write('\n');
		fw.write(100);
		fw.write('\n');
		fw.write('A');
		fw.write('\n');
		fw.write("Hello Good morning");
		fw.write('\n');
		fw.write('B');
		fw.flush();
		fw.close();
		System.out.println("main method ended ");
	}
}
