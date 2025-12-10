package com.oops;

import java.util.Scanner;

//WAP to find Areas of Triangle, Rectangle, Circle and Square
//AT : 0.5 * B*H
//AR : L * B 
//AS : S*S 
//AC : PI*r*r

public class TestMOLDemo3 {

	void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter length & breadth ");
		double l = sc.nextDouble();
		double b = sc.nextDouble();
		System.out.println("Area of Reactngle : " + findArea(l, b));

		System.out.println("Enter Radius: ");
		double r = sc.nextDouble();
		System.out.println("Area of Circle : " + findArea(r));

	}

	double findArea(double r) {
		return Math.PI * r * r;
	}

	double findArea(double length, double breadth) {
		return length * breadth;
	}
}
