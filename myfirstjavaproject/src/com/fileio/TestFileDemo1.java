package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started !");

		File f1 = new File("C:\\Users\\srknt\\Srikanth Java\\test", "Hello2.txt");

		if (f1.exists()) {
			System.err.println("The file with this name already existed !");
		} else {
			f1.createNewFile();
		}

		System.out.println(f1.getTotalSpace());
		System.out.println(f1.getAbsolutePath());
		System.out.println(f1.getCanonicalPath());
		System.out.println(f1.getAbsoluteFile());
		System.out.println(f1.getCanonicalFile());

		System.out.println(f1.getFreeSpace());
		System.out.println(f1.getUsableSpace());

//		f1.createNewFile();
//		f1.delete();

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth3.txt");
		f.delete();
//		boolean isFileCreated = f.createNewFile();
//
//		if (isFileCreated) {
//			System.out.println("file has been created successfully !!");
//		} else {
//			System.err.println("Something went wrong !!");
//		}

		System.out.println("main method ended !");
	}
}
