package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo2 {

	public static void main(String[] args) throws IOException {

		File f1 = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Sri5");
		f1.mkdir();

		File f2 = new File(f1, "srikanth1.txt");
		f2.createNewFile();

		File f = new File("C:\\Users\\srknt\\Srikanth Java");
		String[] names = f.list();
		int count = 0;

		for (String name : names) {
			System.out.println(name);
			count++;
		}

		System.out.println(count);

	}

}
