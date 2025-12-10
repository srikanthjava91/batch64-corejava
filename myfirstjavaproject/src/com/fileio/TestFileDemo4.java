package com.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestFileDemo4 {

	public static void main(String[] args) throws IOException {

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\vcube.txt");
		FileReader fr = new FileReader(f);
//		Reads a single character.
		int c = fr.read();
		while (c != -1) {
			System.out.print((char) c);
			c = fr.read();
		}
		fr.close();
	}
}
