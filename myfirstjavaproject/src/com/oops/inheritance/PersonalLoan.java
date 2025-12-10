package com.oops.inheritance;

//Sub or Derived or Child 
public class PersonalLoan extends LoanImpl {

	void getPersonalLoanDocmentInfo() {
		System.out.println("Personal Loan Documents have submitted successfully !");
	}

	public static void main(String[] args) throws Exception {
		System.out.println("Welcome Vcube Personal Loan Banking");
		System.out.println(BANK_NAME);

//		By using, Child Object & child reference, 
//		We can call both Parent and child class functionalities.
		PersonalLoan pl = new PersonalLoan();
		System.out.println(pl.address);

//		By using, Parent Object & Parent reference,
//		We can call only Parent class functionalities.
		LoanImpl l1 = new LoanImpl();

//		Q) Can we store Child object into Parent reference ..? Yes 
//		This process is called, UpCasting.  
//		(Abstraction if it is with the interface Parent types & we can achieve Dynamic Dispatching)
//		By using,Child object & parent reference
//		We can call only Parent class functionalities.
		LoanImpl l2 = new PersonalLoan();

//		Q) Can we store Parent object into child reference ..? No
		// CE : Type mismatch: cannot convert from LoanImpl to PersonalLoan
//		Note : Down-casting is not possible in java 
//		If you try to Type-cast with child class, it will compile successfully.
//		We can access bothe parent & child functionalities but we will get below Runtime Exception 
//		java.lang.ClassCastException:
//		PersonalLoan pl2 = (PersonalLoan) new LoanImpl();
//		pl2.getAddressInfo();

		double sal = pl.getSalaryInfo();
		int cs = pl.getCibilSore();
		int age = pl.getCustomerAge();

		if (sal >= 700000.00 && cs >= 750 && age >= 22) {
			System.out.println("Herty Congrtulations, You loan got approved !!");
			System.out.println("Your Loan ROI is : " + pl.getLoanROI());
			System.out.println("Can you please confirm address details : ");

			String address = pl.getAddressInfo();
			System.out.println("Address of the Customer : " + address);
			pl.getPersonalLoanDocmentInfo();
		} else {
			System.out.println("Sorry ");
		}
	}
}
