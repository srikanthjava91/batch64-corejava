package com.excepionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestExDemo15 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
//		System.out.println(10 / 0);
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth.txt");
		try (FileReader fr = new FileReader(f)) { // ⭐ try-with-resources
			int i = fr.read();
			while (i != -1) {
				System.out.print((char) i);
				i = fr.read();
				Thread.sleep(100);
			}

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("main method ended ");
	}

}
