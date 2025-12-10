package com.constructors;

public class Product {

	int pid;
	String pname;
	double price;

	public Product() {
		this(1, "unknown", 100.00);
		System.out.println("No arg constructor !!");
	}

	public Product(int pid) {
		this(4,"unknown",100.0);
		System.out.println("one arg constructor !!");
//		this.pid = pid;

	}

	public Product(int pid, String pname, double price) {
		
		this.pid = pid;
		this.pname = pname;
		this.price = price;
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		Product p = new Product();
		p.show();
		
		Product p1 = new Product(2);
		p1.show();
		
	}

	void show() {
		System.out.println();
		System.out.println("Product ID : " + pid);
		System.out.println("Product Name : " + pname);
		System.out.println("Product Price : " + price);
	}

}
