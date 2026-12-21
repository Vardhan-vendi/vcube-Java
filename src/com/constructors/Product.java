package com.constructors;

import java.util.Scanner;
//1. Create a Product class with productName and price. 
//Inside the parameterized constructor and
//print the data by using display() method 

public class Product {
	String productName;
	double price;

	Product(){
		this("UNKNOWN",0.0);
	}

	Product(String productName) {
		this(productName, 0.0);
	}

	Product(double price) {
		this("UNKNOWN", price);
	}

	Product(String productName, double price) {
		this.productName = productName;
		this.price = price;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String productName = sc.nextLine();
		double price = sc.nextDouble();
		Product p;
		
		if(productName.isBlank() && price<=0) {
			 p =new Product();
		}else if(!productName.isBlank()&&price <=0 ) {
			 p =new Product(productName);
		}else {
			p =new Product(productName,price);			
		}
		
		p.display();
		sc.close();
		
		
	}
	void display() {
		System.out.println("product Name : " +this.productName);
		System.out.println("product Price : " +this.price);
	}

}
