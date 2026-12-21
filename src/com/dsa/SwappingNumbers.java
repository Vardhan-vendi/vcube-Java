package com.dsa;
/*
 * Write a Java program to swap two numbers using a temporary variable.
 * Read two numbers from the user and display the values before and after swapping.
 */

import java.util.Scanner;
public class SwappingNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		System.out.println(num1);
		System.out.println(num2);
		System.out.println("*****************************");
		swapWithTemp(num1, num2);
		swapWithoutTemp(num1, num2);
		swapWithBits(num1, num2);
		sc.close();
	}
	
	public static void swapWithBits(int num1,int num2) {
		num1 = num1 ^ num2;
		num2 = num1 ^ num2;
		num1 = num1 ^ num2;
		System.out.println("SWAPPING WITH BITS...");
		System.out.println(num1);
		System.out.println(num2);
	}
	
	public static void swapWithoutTemp(int num1,int num2) {
		num1 = num1+num2;
		num2 = num1-num2;
		num1 = num1-num2;
		System.out.println("SWAPPING WITHOUT TEMP...");
		System.out.println(num1);
		System.out.println(num2);
	}
	public static void swapWithTemp(int num1,int num2) {
		int temp;
		temp= num1;
		num1  = num2;
		num2 = temp;
		System.out.println("SWAPPING WITH TEMP...");
		System.out.println(num1);
		System.out.println(num2);
	}
}
