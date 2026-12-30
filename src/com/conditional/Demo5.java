package com.conditional;

import java.util.Scanner;

//
//ATM Withdrawal System
//- Ask the user to enter their PIN.
//- If PIN is correct, ask for withdrawal amount.
//- If balance is sufficient, allow withdrawal.
//- Otherwise, display insufficient balance.
//- If PIN is incorrect, deny access.
public class Demo5 {

	static final int PIN = 7777;
	static  double balance = 50000.75;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.err.print("Enter your  4-digit  ATM pin :");
		int userPin = sc.nextInt();
		if(userPin == PIN) {
			System.err.println("please enter withdraw amount :");
			double withdrawAnmount = sc.nextDouble();
			if(withdrawAnmount <= balance) {
				
				System.out.println("withdraw done..");
				System.out.println("curren balance = " + (balance-withdrawAnmount));
			}
			else {
				System.out.println("in sufficient funds...");
			}
		}else {
			System.out.println("access denied...!");
		}

	}

}
