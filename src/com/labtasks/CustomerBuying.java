package com.labtasks;

//1. Write a Java Program to complete below requirement
//		a) Declare a priceOfPencil = 7
//		b) a user has 100 rupees in his account he is trying to purchase the pencils 
//
//	`	c) calculate  how many pencils he can purchase with the amount he have and display the remaining balance


import java.util.Scanner;
public class CustomerBuying {
	static int priceOfPencil = 7;
	

	public static void main(String... args) {
		int user_amount;
		int isDone = 1;
		
		try(Scanner sc = new Scanner(System.in)){
			while(isDone == 1) {
				user_amount = sc.nextInt();
				pencilsPurchased(user_amount);
				remainingAmount(user_amount);
				
				System.out.println("*****************************************");
				System.out.println("do you wanna continue..if yes, type 1 ;if no type 0");
				isDone = sc.nextInt();
				
			}
			}catch(Exception e) {
				System.out.println("error :" + e.getMessage());
				
			}
		System.out.println("******** thank you************");
		}

	
	
	static void pencilsPurchased(int amount) {
		int total_items = amount/CustomerBuying.priceOfPencil;
		System.out.println("Number of pencils brought:" + total_items);
		System.out.println("amount spent :" + (total_items * CustomerBuying.priceOfPencil));
	}
	static void remainingAmount(int amount) {
		System.out.println("Remaining amount :" + (amount% CustomerBuying.priceOfPencil));
	}
}
