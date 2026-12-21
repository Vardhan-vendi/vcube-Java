package com.conditional;


//1. Take an integer input and print "Positive" if the number is greater than zero. if the number is less than zero print "negative".
//
//2. Store a hardcoded string "Java123". Take a string input and print "Access Granted" if both strings match.
//
//3. Given an integer, print "Even" if it is divisible by 2 else print "odd"

import java.util.Scanner;

public class IfElseStatements {
	
		
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			String str= "Java123";
			
			System.err.print("Enter the number : ");
			int num = sc.nextInt();
			if(isPositive(num))
				System.out.println(num + " POSITIVE...!");
			else
				System.out.println(num  + " NEGATIVE...!");
			
			if(isEven(num))
				System.out.println(num + " EVEN...!");
			else
				System.out.println(num  + " ODD...!");
			
			System.err.print("Enter the exact String 'Java123' :");
			sc.nextLine();
			String input = sc.nextLine();
			if(isValid(str,input))
				System.out.println(" Access Granted...!");
			else
				System.out.println("Access Denied");
			
			
			
		}
		public static boolean isPositive(int num) {
			return num>0;
		}
		public static boolean isEven(int num) {
			return num %2 == 0;
		}
		public static boolean isValid(String str,String input) {
			return str.equals(input);
		}
		
		
}

