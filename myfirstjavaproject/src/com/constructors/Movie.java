package com.constructors;

class TestMovie {
	public static void main(String[] args) {
		Movie m = new Movie();
	}
}

public class Movie {

	String name;
	String director;
	String hero;
	String heroine;
	double budget;

	Movie() {
		System.out.println("No arg constructor called !");
	}

	public Movie(String director) {
		System.out.println("one arg constructor called for director !");
		this.director = director;
	}

	Movie(Movie m1, String hero, double budget) {
		System.out.println("Two arg constructor called for hero & budget + Object info ");
		this.director = m1.director;
		this.hero = hero;
		this.budget = budget;

	}

	Movie(Movie m2, String heroine, String name) {
		System.out.println("Two arg constructor called for Heroine & name of the movie + Object info ");
		this.director = m2.director;
		this.hero = m2.hero;
		this.budget = m2.budget;
		this.heroine = heroine;
		this.name = name;
	}

	public static void main(String[] args) {
		System.out.println("main method started from Movie  ");

		Movie m = new Movie();
		m.show();

		Movie m1 = new Movie("Rajamouli");
		m1.show();

		Movie m2 = new Movie(m1, "Mahesh Babu", 5000000000.00);
		m2.show();

		Movie m3 = new Movie(m2, "Priyanka Chopra", "Gudachari 007");
		m3.show();
	}

	void show() {
		System.out.println("*******************************");
		System.out.println("Name of the Movie : " + name);
		System.out.println("Director of the Movie : " + director);
		System.out.println("Hero of the Movie : " + hero);
		System.out.println("Heroine of the Movie : " + heroine);
		System.out.println("Budget of the Movie : " + budget);
		System.out.println("*******************************");

	}

}
