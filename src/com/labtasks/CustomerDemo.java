package com.labtasks;

class Customer {
	String AccountNumber;
	String HolderName;
	String Mobile;
	Double Balance;
	String Branch;

	void createCustomer(String AccountNumber, String HolderName, String Mobile, Double Balance, String Branch) {
		this.AccountNumber = AccountNumber;
		this.HolderName = HolderName;
		this.Mobile = Mobile;
		this.Balance = Balance;
		this.Branch = Branch;
	}
	void display() {
		System.out.println("*********************************");
		System.out.println("Customer details........."+
				"\n AccountNumber--->" + this.AccountNumber+
				"\n roll--->" +this.HolderName +
				"\n batch--->" +this.Mobile+
				"\n Balance--->" +this.Balance+
				"\n this.Branch--->" +this.Branch
				);
		System.out.println("*********************************");
	}
}

public class CustomerDemo {

	public static void main(String[] args) {
		Customer c1 = new Customer();
		Customer c2 = new Customer();
		Customer c3 = new Customer();
		
		c1.createCustomer("vardhan","24jnf00087","9100397713",25000.00,"mca");
		c2.createCustomer("madhuri","24jnf00053","9100397713",45000.00,"mca");
		c3.createCustomer("yasho","24jnf00000","9100397713",35000.00,"btech");

		c1.display();
		c2.display();
		c3.display();
	}

}
