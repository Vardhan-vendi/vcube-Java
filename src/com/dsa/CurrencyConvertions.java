package com.dsa;

import java.util.Scanner;

public class CurrencyConvertions {
	final static double USD = 83.50;
	final static double EUR = 90.20;
	final static double GBP = 105.80;
	final static double JPY = 0.55;
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Select the currency TYpe you want : ");
		int currenecyType = sc.nextInt();
		
		while(true) {
			System.out.print("Enter the amount in RS : ");
			double amount = sc.nextDouble();
			Object res = switch(currenecyType) {
			case 1 -> {
				yield (amount / USD) ; 
				
			}
			case 2 -> {
				yield (amount / EUR) ; 
			}
			case 3 -> {
				yield (amount / GBP) ; 
			}
			case 4 -> {
				yield (amount / JPY) ; 
			}
			default ->{
				System.out.println("choose the valid option : ");
				yield "INVALID CONVERTION" ;
			}
			
			};
			System.out.println("converted amount : " +res);
			System.out.println("Do you wanna try again : ");
			System.out.println("Type 'y' for yes or 'n' for no .");
			if(!sc.next().trim().equalsIgnoreCase("y")) {
				break;
			}
			
		}
		
		System.out.println("****THANK YOU*************** ");
		
		
	}

}
