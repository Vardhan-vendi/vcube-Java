package com.methodprojects;

import java.math.BigDecimal;
import java.math.BigInteger;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Module 1: Customer registration
		1. Accept customer name.
		2. Generate or accept a large account number using BigInteger.
		3. Accept initial deposit using BigDecimal.
		4. Store multiple customer accounts.
		5. Maintain account status.
 */
/// MAINTAIN THE TRANSACTION STAUS
enum AccountStatus {
	Active, InActive
}


/// CUSTOMER CLASS
class Customer {
	String customer_name;
	BigInteger account_number;
	BigDecimal current_balance = BigDecimal.ZERO;
	AccountStatus customer_status = AccountStatus.Active;

	boolean setCustomerName(String customer_name) {
		customer_name = customer_name.trim();
		if (customer_name.isEmpty() || !customer_name.matches("[A-Za-z ]+")) {
			System.err.println("please enter the valid name");
			return false;

		}
		this.customer_name = customer_name;
		return true;
	}

	boolean setAccountNumber(BigInteger account_number) {

		if (!((account_number.compareTo(BigInteger.ZERO) > 0) && account_number.toString().length() == 5)) {
			System.out.println("please, Enter valid 5 digit account number");
			return false;
		}
		this.account_number = account_number;
		return true;

	}

	boolean deposit(BigDecimal deposit_amount) {
		if (!(deposit_amount.compareTo(BigDecimal.ZERO) > 0)) {
			System.err.println("please enter the valid balance");
			return false;
		}

		this.current_balance = current_balance.add(deposit_amount);
		return true;

	}

	boolean withdraw(BigDecimal withdraw_amount) {
		if ((withdraw_amount.compareTo(BigDecimal.ZERO) > 0) && (withdraw_amount.compareTo(this.current_balance) <= 0)) {
			this.current_balance = current_balance.subtract(withdraw_amount);
			return true;
		}
		System.err.println("please enter the valid balance");
		return false;

	}

	BigDecimal getBalance() {
		return this.current_balance;
	}
	
	
	
}




/// AAPLICATION CLASS
public class BankingFinancialTransactionManagementSystem {
	static Scanner sc = new Scanner(System.in);

	static List<Customer> customers = new ArrayList<Customer>();
	
				///	DRIVER MAIN METHOD
	public static void main(String[] args) {
		int option ;
		System.out.println("""
				WELCOME TO THE BANK OF FINANCE & TRANSACTIONS
				*********************************************
				""");
		
		
		while(true) {
			System.out.println("""
					SERVICES OFFERED
					----------------
					1.CREATE THE CUSTOMERS
					2.DISPLAY CUSTOMER INFO
					3.DEPOSIT AMOUNT
					4.WITHDRAW AMOUNT
					5.Exit
				""");
				System.out.println("enter the service option :");
				option = sc.nextInt();
				sc.nextLine();
				
				
			switch(option) {
			case 1 ->{
				createCustomer();
				
			}
			case 2 ->{
				if(customers.isEmpty()) {
					System.out.println("please create a customer....");
					continue;
				}
				for(Customer c : customers) {
					displayCustomerDetails(c);
				}
			}
			case 3 ->{
				boolean isValid; 
				int count = 0;
				do {
					System.out.println("Enter the account number :");
					BigInteger account_number =sc.nextBigInteger();
					System.out.println("Enter the amount to deposit: ");
					BigDecimal amount = sc.nextBigDecimal();
					isValid = depositAmount(amount, account_number);
					count++;
				}while(!isValid && count<= 3);
				
			}
			case 4 ->{
				boolean isValid; 
				int count = 0;
				do {
					System.out.println("Enter the account number :");
					BigInteger account_number =sc.nextBigInteger();
					System.out.println("Enter the amount to wihdraw: ");
					BigDecimal amount = sc.nextBigDecimal();
					isValid = withdrawAmount(amount, account_number);
					count++;
				}while(!isValid && count<= 3);
				
				System.out.println("************** THANK YOU ******************");
				return;
			}
			case 5 ->{
				System.out.println("************** THANK YOU ******************");
				return;
			}
		}
		

	}

	}
	
	/// CHECKING DUPLICATE ACCOUNT NUMBERS...
	static boolean isAccountNumberExists(BigInteger account_number) {
			for(Customer c : customers) {
				if(account_number.compareTo(c.account_number) == 0) {
					System.err.println("customer already existing.");
					return true;
				}
			}
			return false;
		}

	
	/// CREATING THE CUSTOMER
	static void createCustomer() {
		Customer c = new Customer();
		boolean isValid;
		do {
			System.out.println("Enter Customer Name:");
			String customer_name = sc.nextLine();
			isValid = c.setCustomerName(customer_name);

		} while (!isValid);

		do {
			System.out.println("Enter 5 digit account number");
			BigInteger account_number = sc.nextBigInteger();
			isValid = isAccountNumberExists(account_number) ? false : c.setAccountNumber(account_number);

		} while (!isValid);

		do {
			System.out.println("Enter initial Deposit Amount");
			BigDecimal initial_deposit_amount = sc.nextBigDecimal();
			isValid = c.deposit(initial_deposit_amount);

		} while (!isValid);
		customers.add(c);
	}

	
	/// DISPLAYING CUSTOMER DETAILS
	static void displayCustomerDetails(Customer c) {
		System.out.println("*******************************************************************");
		
		System.out.println("""
				CUSTOMER INFO
				~~~~~~~~~~~~~
				""");

		System.out.println("Customer name : " + c.customer_name);
		System.out.println("Customer Account number : " + c.account_number);
		System.out.println("Current Balance : " + c.current_balance);
		System.out.println("*******************************************************************");

	}
	static Customer findCustomerByAccountNumber(BigInteger account_number) {
		if(!customers.isEmpty()) {
			for(Customer c : customers) {
				if(account_number.compareTo(c.account_number) == 0) {
					return c;
				}
			}
			
		}
		System.out.println("no customers existed");
		return null;
		
	}

	///  DEPOSITING THE AMOUNT TO HIS SAME ACCOUNT
	static boolean depositAmount(BigDecimal amount,BigInteger account_number) {
		Customer c = findCustomerByAccountNumber(account_number);
		if(c == null) {
			System.err.println("Not a valid account number(may be not exist)");
			return false;
		}
		if(amount.compareTo(BigDecimal.ZERO) <= 0 ) {
			System.err.println("invalid amount...");
			return false;
		}
		
		return c.deposit(amount);
		
	}
	
	static boolean withdrawAmount(BigDecimal amount,BigInteger account_number) {
		Customer c = findCustomerByAccountNumber(account_number);
		if(c == null) {
			System.err.println("Not a valid account number(may be not exist)");
			return false;
		}
		if(amount.compareTo(BigDecimal.ZERO) <= 0 ) {
			System.err.println("invalid amount...");
			return false;
		}
		return c.withdraw(amount);
	}
	
	static boolean transforAmount(BigInteger source_account_number,BigInteger destination_account_number,BigDecimal amount) {
		Customer source_customer = findCustomerByAccountNumber(source_account_number);
		if(source_customer== null) {
			System.err.println("Not a valid  source account number(may be not exist)");
			return false;
		}
		Customer destination_customer = findCustomerByAccountNumber(destination_account_number);
		if(destination_account_number== null) {
			System.err.println("Not a valid  destination account number(may be not exist)");
			return false;
		}
		
		
		return true;
	}
}
