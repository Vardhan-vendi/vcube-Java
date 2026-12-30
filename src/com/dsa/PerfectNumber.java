package com.dsa;

import java.util.Scanner;

/// perfect Numbers are such numbers whose sum of all its factors(excepts number
/// itself) is equal to the given number.
public class PerfectNumber {

	public static boolean isPerfectNumber(int num) {
		System.out.println("""
					========================================
					       IS PERFECT NUMBER..?
					========================================
				""");
		int factorSum = 0;
		for (int i = 1; i <= num / 2; i += 1) {
			if (num % i == 0) {
				factorSum += i;
			}
		}

		return factorSum == num;
	}

	public static boolean isPrimeNumber(int num) {
		System.out.println("""
					========================================
					       IS PRIME NUMBER..?
					========================================
				""");
		for (int i = 2; i * i <= num; i++) {
			if (num % i == 0) {
				return false;
			}
		}

		return true;
	}

	public static void findAllprimeNumbers(int end) {
		for (int num = 2; num <= end; num++) {

			boolean isPrime = true;
			for (int i = 2; i * i <= num; i++) {
				if (num % i == 0) {
					isPrime = false;
					break;
				}

			}

			if (isPrime) {
				System.out.print(num + "  ");
			}
		}

	}

	public static void main(String[] args) {
		
		 System.out.println("""

		            1. Check Perfect Number
		            2. Check Prime Number
		            3. Find Prime Numbers
		            0. Exit

		            """);

		Scanner sc = new Scanner(System.in);

//	==================================================
		end: while (true) {

			System.out.print("please select the operation : ");
			int option = sc.nextInt();

			switch (option) {
			case 1 -> {
				System.out.print("Enter the Number : ");
				int num = sc.nextInt();
				if (isPerfectNumber(num)) {
					System.out.println("****************************");
					System.out.println("ANS:   PERECT NUMBER");
					System.out.println("****************************");
				} else {
					System.out.println("****************************");
					System.out.println("ANS:   NOT PERECT NUMBER");
					System.out.println("****************************");
				}
			}

			case 2 -> {
				System.out.print("Enter the Number : ");
				int num = sc.nextInt();
				if (isPrimeNumber(num)) {
					System.out.println("****************************");
					System.out.println(" ANS:  PRIME NUMBER");
					System.out.println("****************************");
				} else {
					System.out.println("****************************");
					System.out.println("ANS:    NOT PRIME NUMBER");
					System.out.println("****************************");
				}
				
			}
			case 3 -> {
				System.out.print("Enter the Number : ");
				int num = sc.nextInt();
				findAllprimeNumbers(num);
			}
			case 0 -> {
				break end;
			}

			default -> {
				System.out.println("update on the way : ");
			}
			}
			System.out.println("");
			System.out.println("========================================");
			System.out.println("do you wanna try again : ");
			System.out.print("Type 'y' for YES or 'n'  for NO :");
			if (!sc.next().equalsIgnoreCase("y")) {
				break end;
			}

		}

		System.out.println("THANK YOU ...");
	}

}
