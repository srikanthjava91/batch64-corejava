package com.fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {

	private static final long serialVersionUID = 1L;
	String username = "Srikanth";
	transient String password = "Java#456";

}

//Serialization 
public class TestFileDemo8 {

	public static void main(String[] args) throws IOException {
		System.out.println("mian method started !");

		// Serialization
		Employee emp1 = new Employee();
		FileOutputStream fos = new FileOutputStream("C:\\Users\\srknt\\Srikanth Java\\test\\Sri.ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(emp1);

	}

}
