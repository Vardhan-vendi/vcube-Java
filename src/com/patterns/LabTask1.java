package com.patterns;

import java.util.Scanner;

//1. Given an integer n (e.g., n = 5), print its multiplication table up to 10 (e.g., 5 x 1 = 5).
//
//2. Given a positive integer n (e.g., n = 5), calculate its factorial (5 * 4 * 3 * 2 * 1 = 120).



public class LabTask1 {
	static void table(int n) {
		for (int i = 1; i <= 10; i++) {
			System.out.println(n + " * " + i + " = " + (n * i));
		}
	}

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.print("enter the table you want : ");
			int n = sc.nextInt();
			
			table(n);
			System.out.println("Baga Chadhuv koni bagupaduu...");
	}

}
