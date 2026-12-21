package com.constructors;

import java.util.Scanner;
public class EmployeeConstructor {
	String EmployeeName;
	Double salary;
	String CompanyName;
	static Scanner sc = new Scanner(System.in);
	EmployeeConstructor(String EmployeeName,Double salary,String CompanyName){
		this.EmployeeName = EmployeeName;
		this.salary = salary;
		this.CompanyName=CompanyName;
	}
	
	public static void main(String[] args) {
		System.out.println("START GIVING DATA");
		
		String EmployeeName = sc.nextLine();
		Double salary = sc.nextDouble();
		sc.nextLine();
		String CompanyName= sc.nextLine();
		
		
		EmployeeConstructor e1Constructor = new EmployeeConstructor(EmployeeName,salary,CompanyName);
		e1Constructor.displayEmployee();
		sc.close();
	}
	
	void displayEmployee() {
		System.out.println("EMPLOYEE NAME : "+ EmployeeName);
		System.out.println(" SALARY : "+ salary);
		System.out.println("COMPANY NAME  : "+ CompanyName);
		System.out.println("*****************************************");
	}
}
