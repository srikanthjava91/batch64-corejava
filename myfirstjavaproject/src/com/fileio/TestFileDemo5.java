package com.fileio;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TestFileDemo5 {

	public static void main(String[] args) throws IOException {

		System.out.println("main method started ");
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\vcube2.txt");
		FileWriter fw = new FileWriter(f, true);
		BufferedWriter bw = new BufferedWriter(fw);

		bw.write("Good morning");
		bw.newLine();
		bw.write('A');
		bw.newLine();
		bw.write(100);
		bw.newLine();
		bw.flush();

		bw.close();
		fw.close();

	}

}
