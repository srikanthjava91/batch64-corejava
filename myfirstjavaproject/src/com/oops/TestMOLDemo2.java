package com.oops;

public class TestMOLDemo2 {

	void main() {
		System.out.println("main method ");
		addition();
		addition(10);
		getName("Aditya");
		getName(null);

//		addition(10, 20);
	}

	void getName(String name) {
		System.out.println("string args  : " + name);
	}

	void getName(Object name) {
		System.out.println("Object args  : " + name);
	}

	void addition() {
		System.out.println("no arg method with void");
	}

//	void addition(int i) {
//		System.out.println("addition with int args ");
//	}

//	void addition(long i) {
//		System.out.println("addition with long args ");
//	}

	void addition(float i) {
		System.out.println("addition with float args ");
	}

//	void addition(double i) {
//		System.out.println("addition with double args ");
//	}

//	void addition(int i, int j) {
//		System.out.println("addition with int,int args ");
//	}

//	void addition(int i, long j) {
//		System.out.println("addition with int,long args ");
//	}

	void addition(int i, float j) {
		System.out.println("addition with int,float args ");
	}

	void addition(float i, int j) {
		System.out.println("addition with float,int args ");
	}
//
//	void addition(float i, float j) {
//		System.out.println("addition with float,float args ");
//	}

}
