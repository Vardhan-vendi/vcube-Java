package com.methodprojects;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

/// 1. Write a Java program to calculate the total and average marks by comma seperated input:
public class MethodDemo {

	public static double total_marks(int... marks) {
		double total = 0;
		for (int i : marks) {
			total += i;
		}
		return total;

	}

	public static double average(int... marks) {
		int size = marks.length;
		double average = total_marks(marks) / size;
		return average;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String input = sc.nextLine();
		
		String[] values = input.split(",");
		int[] marks = new int[values.length];
		
		for(int i =0;i<values.length;i++) {
			marks[i] = Integer.parseInt(values[i].trim());
		}
		
		System.out.println("Total marks: " + total_marks(marks));
		System.out.println("Average marks: " + average(marks));
		
		System.out.println("*****************************************");
		sc.useDelimiter(",\\s*");
		List<Integer> new_marks = new ArrayList<Integer>();
		
		while(sc.hasNextInt()) {
			new_marks.add(sc.nextInt());
		}
		
		for(int a : new_marks) {
			System.out.println(a);
		}
		
		
		sc.close();
	}
}
