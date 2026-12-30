package com.conditional;

import java.util.Scanner;

/*
1. Take a person's age as input. Print if they are eligible to vote (18+). If they are 60 or older, also print that they qualify for senior citizen benefits.


*/
public class Demo3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("enter the age: ");
		int age  = sc.nextInt();
		
		if(age<=18) {
			System.err.println("your are not eligible...");
		}else {
			System.out.println("you are elligible to vote");
			if(age >=60) {
				System.out.println("congratulations, you are eligible for senior citizen benefits");
			}
		}
		
		System.out.println("THANK YOU ... ANTHAA SWAHAA..");
	}
	
	
	
}
