package com.conditional;

import java.util.Scanner;

/*
 * 1. Calculate the total electricity bill based on units consumed:
      • First 50 units: ₹0.50/unit
      • Next 100 units (51–150): ₹0.75/unit
      • Next 100 units (151–250): ₹1.20/unit
      • Above 250 units: ₹1.50/unit

2. Check if a given year is a leap year using nested conditions:• Divisible by 4 -> Check if divisible by 100 -> If yes, must also be divisible by 400.
 */

public class Demo6 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("enter the units consumed : ");
		double units = sc.nextDouble();
		double unitsBill = unitsBill(units);
		if(unitsBill == -1) {
			System.out.println("Invalid units you provided or you may be getting govt. benefits");
		}else {
			System.out.println("Units consumed : " +units);
			System.out.println("total units cost : " + unitsBill);
		}
		
		System.out.print("Enter the year : ");
		int year = sc.nextInt();
		
		boolean isLeap = isLeapYear(year);
		if(isLeap) {
			System.out.println("Leap year.");
		}else {
			System.out.println("Non leap year");
		}
		
	}
	
	public static double unitsBill(double units) {
		if(units >=0 && units <= 50) {
			return units * 0.50; 
		}
		else if(units > 50 && units <=150) {
			return units * 0.75; 
		}
		if(units > 150 && units<= 250) {
			return units * 1.20; 
		}
		if(units >250) {
			return units * 1.50; 
		}
		else {
			return -1;
		}
	}

	
	public static boolean isLeapYear(int year) {
		return year % 400 == 0 || (year %4 == 0 && year %100 !=0);
	}
}
