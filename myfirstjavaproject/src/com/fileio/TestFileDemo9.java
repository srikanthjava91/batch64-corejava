package com.fileio;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestFileDemo9 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		// De-Serialization
		FileInputStream fis = new FileInputStream("C:\\Users\\srknt\\Srikanth Java\\test\\Sri.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Employee emp2 = (Employee) ois.readObject();
		System.out.println(emp2.username);
		System.out.println(emp2.password);
		
		ois.close();
		fis.close();
	}

}
