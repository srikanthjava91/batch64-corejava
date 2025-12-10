package com.langfunda.methods;

import java.util.Scanner;

//with return type + with arguments.
//WAP to find Area of Circle, Area of Rectangle and Area of Triangle 
//Area of Circle = Pi*R^2
//Area of Triangle =  base* height/2
//Area of Rectangle = L*B 
public class TestMethodsDemo7 {

	double findAreaOfCircle(double r) {
		double pi = Math.PI;// 3.141592...
		double arCir = pi * r * r;//
		return arCir;
	}

	double findAreaOfTriangle(double base, double height) {
		double arTri = base * height / 2;
		return arTri;
	}

	double findAreaOfRectangle(double l, double b) {
		double arRect = l * b;
		return arRect;
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		// Creating Scanner object for reading elements from console
		Scanner sc = new Scanner(System.in);

		// Creating object for calling instance methods
		TestMethodsDemo7 t = new TestMethodsDemo7();

		System.out.println("*********Area of Circle******************");
		// reading the radius from Scanner
		System.out.println("Enter radius !");
		double r = sc.nextDouble();
		// Calling findAreaOfCircle and passing radius
		double areaOfCircle = t.findAreaOfCircle(r);
		// Representing Area of circle
		System.out.println("Area of Circle : " + areaOfCircle);

		System.out.println("*********Area of Triangle******************");
		System.out.println("Enter Base :");
		double ba = sc.nextDouble();

		System.out.println("Enter Height :");
		double h = sc.nextDouble();

		double areaOfTriangle = t.findAreaOfTriangle(ba, h);
		System.out.println("Area of Triangle : " + areaOfTriangle);

		System.out.println("************Area of Rectangle***************");
		System.out.println("Enter l :");
		double l = sc.nextDouble();

		System.out.println("Enter b :");
		double b = sc.nextDouble();
		double areaOfRectangle = t.findAreaOfRectangle(l, b);
		System.out.println("Area of Rectangle " + areaOfRectangle);
		sc.close();
	}

}
