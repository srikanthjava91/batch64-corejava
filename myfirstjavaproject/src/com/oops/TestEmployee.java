package com.oops;

public class TestEmployee {

	static void show(Employee e) {
		System.out.println(e.getEid());
		System.out.println(e.getEage());
		System.out.println(e.getEname());
		System.out.println(e.getEsal());
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		Employee e1 = new Employee();
			e1.setEid(72);
			e1.setEage(25);
			e1.setEname("Tialk Varma");
			e1.setEsal(100000.00);
		show(e1);

		Employee e2 = new Employee();
			e2.setEid(4);
			e2.setEage(24);
			e2.setEname("Abhishek Sharma");
			e2.setEsal(100000.00);
		show(e2);

//		 Stopping the direct access
//		e1.eid = 22;
//		e1.ename = "Tilak Varma";
//		e1.eage = 26;
//		e1.esal = 100000.00;
//		e1.eid = 45;
//
//		System.out.println(e1.eid);
//		System.out.println(e1.ename);
//		System.out.println(e1.eage);
//		System.out.println(e1.esal);

	}
}
