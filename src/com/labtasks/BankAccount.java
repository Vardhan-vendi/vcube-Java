package com.labtasks;

public class BankAccount {
	static int accountNumberCount = 24330; 
	int accountNumber;
	String holderName;
	long mobile;
	static String IFSC = "VVB20031124";
	double balance ;
	
	void createAccount(String holderName,long mobile,double balance) {
		this.accountNumber = accountNumberCount++;
		this.holderName =holderName;
		this.mobile = mobile;
		this.balance = balance;
		
		displayAccount();
		
		
	}
	void displayAccount() {
		
		System.out.println("*********************************");
		System.out.println("Customer details........."+
				"\n AccountNumber--->" + this.accountNumber+
				"\n Holder Name--->" +this.holderName +
				"\n Mobile--->" +this.mobile+
				"\n Balance--->" +this.balance+
				"\n IFSC--->" +IFSC
				);
		System.out.println("*********************************");
	}

	public static void main(String[] args) {
		BankAccount h1 = new BankAccount();
		BankAccount h2 = new BankAccount();
		BankAccount h3 = new BankAccount();
		h1.createAccount("vardhan", 9100397713L, 25000.100);
		h1.createAccount("Shiva", 9100397715L, 35000.100);
		h1.createAccount("swarna", 9000397713L, 55000.100);
	}

}
