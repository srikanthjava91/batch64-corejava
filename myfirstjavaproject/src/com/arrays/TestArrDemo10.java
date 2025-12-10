package com.arrays;

public class TestArrDemo10 {

	public static void main(String[] args) {

		Employee emp1 = new Employee(1, "Shravya", 21, 600000.00);
		Employee emp2 = new Employee(2, "Akshaya", 21, 500000.00);
		Employee emp3 = new Employee(3, "Murali", 22, 700000.00);
		Employee emp4 = new Employee(4, "Sunil", 22, 800000.00);
		Employee emp5 = new Employee(5, "Vasanth", 22, 900000.00);

		Employee[] empArr = new Employee[5];// 0 1 2 3 4

		empArr[0] = emp1;
		empArr[1] = emp2;
		empArr[2] = emp3;
		empArr[3] = emp4;
		empArr[4] = emp5;

		for (int i = 0; i < empArr.length; i++) {
			System.out.println(empArr[i]);
		}

	}

}
