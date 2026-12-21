package com.constructors;

//1. Create a Book class with instance variables title (String) 
//and price (double). Write a parameterized constructor
//where the parameter names are identical to the instance variable names,
//and write a display() method to print the book details.

import java.util.Scanner;
public class Book {

	String title;
	double price;

	Book() {

		this("unknown");
	}

	Book(String title) {

		this(title, 0.0);
	}
	Book(Double price){
		this("unknown",price);
	}

	Book(String title, double price) {

		this.title = title;
		this.price = price;
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("main method");  
		
		Book b;
		System.out.print("enter the title : ");
		String title  = sc.nextLine();
		System.out.print("enter the price : ");
		double price = sc.nextDouble();
		
		if(title.isBlank() && price == 0) {
			b= new Book();
		}
		else if(title.isBlank() && price !=0) {
			b = new Book(price);
		}else if(!title.isBlank() && price == 0) {
			b = new Book(title);
		}else {
			b = new Book(title,price);
		}
		
		b.display();
		sc.close();
	}

	void display() {
		System.out.println("""
						BOOK INFO
						---------
				""");
		System.out.println("title of the book: " + this.title);
		System.out.println("price of the book: " + this.price + "₹ only");
	}

}
