package com.languagefundamentals;

//Note : For local variables, we must need to initialize, 

//JVM will not provide default values for local variables.

//Note: If we have static data and local variables are same 
//then the first priority always for local variables.

//Note : We can access static data 
//by using class name and this is the recommended approach.

//Q) Can we Access static data by using Object Reference variables ..? 
//Yes but not recommnded.

//Note: For  local variables we cannot use static, 
//only applicable modifiers for a local variables are final.

//The Purpose of local variables are just for managing temporary data, 
//local variables we cannot access outside of the methods.
public class TestVariablesDemo1 {

	// static + primitive
	static int orgId = 555;

	// static + Object data type
	static String orgName = "Vcube";

	// instance + primitive
	int id;

	// instance + object data type
	String name;

	void method1() {
		System.out.println("method1 called ************");
		int a = 10;
		int b = 20;
		System.out.println(a + b);
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		// Local variables + Primitive
		int orgId = 666;

		// Local variable + Object
		String orgName = "VSS";

		 int a = 100;
		// The local variable a may not have been initialized
		System.out.println(a);
//		System.out.println(TestVariablesDemo1.a);

		// Accessing instance data by using Object reference variable
		TestVariablesDemo1 t1 = new TestVariablesDemo1();
		System.out.println(t1.id);
		System.out.println(t1.name);
		t1.method1();

		System.out.println("***********Accessing local************");
		// Accessing local data directly
		System.out.println(orgId);
		System.out.println(orgName);

		System.out.println("***********Accessing static************");
		System.out.println(TestVariablesDemo1.orgId);
		System.out.println(TestVariablesDemo1.orgName);

		// The static field TestVariablesDemo1.orgId should be accessed in a static way
		// Calling static with Object reference variables is not recommended approach.
		System.out.println("***********Accessing static by using obj ref************");
		System.out.println(t1.orgId);
		System.out.println(t1.orgName);

		TestVariablesDemo1 t2 = null;
		System.out.println(t2.orgId);// 555
//		System.out.println(t2.id);// NPE : NullPointerException --> null (). anything is NPE

	}

}
