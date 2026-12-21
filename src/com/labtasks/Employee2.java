package com.labtasks;
import java.util.Scanner;
//
//Create an "Employee" class with "employeeId", "employeeName", and "salary".
//Create a parameterized constructor and a copy constructor to copy the details 
//of an existing employee into a new object. Generate a unique employee ID for every new object using a static counter.

class EmployeeDemo2{
	int employeeId;
	String employeeName;
	public EmployeeDemo2(Employee2 e) {
	
		this.employeeId = e.employeeId;
		this.employeeName = e.employeeName;
	
		
	}
	
	void display() {
		System.out.println("EMPLOYEE ID : " + this.employeeId);
		System.out.println("EMPLOYEE NAME : " + this.employeeName);
		System.out.println("***************************************");
	}
}


public class Employee2 {
	
		static int id =0 ;
		int employeeId;
		String employeeName;
		double salary;
		
		public Employee2(String employeeName, double salary){
			this.employeeId = ++id;
			this.employeeName = employeeName;
			this.salary = salary;
			
		}
		public Employee2(Employee2 e) {
			this.employeeId = e.employeeId + 1;
			this.employeeName = e.employeeName;
			this.salary = e.salary;
		}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter employee Name : ");
		String employeeName = sc.nextLine();
		System.out.print("Enter salary : ");
		double salary = sc.nextDouble();
		sc.nextLine();
		
		Employee2 emp1 = new Employee2(employeeName,salary);
		emp1.display();
		
		
		System.out.print("Enter employee Name : ");
		employeeName = sc.nextLine();
		System.out.print("Enter salary : ");
		salary = sc.nextDouble();
		sc.nextLine();
		Employee2 emp2 = new Employee2(employeeName,salary);
		emp2.display();
		
		System.out.print("Enter employee Name : ");
		employeeName = sc.nextLine();
		System.out.print("Enter salary : ");
		salary = sc.nextDouble();
		Employee2 emp3 = new Employee2(employeeName,salary);
		emp3.display();
		
		EmployeeDemo2 emp4 = new EmployeeDemo2(emp3);
		emp4.display();
		
	}
	public void display() {
		
		System.out.println("EMPLOYEE ID : " + this.employeeId);
		System.out.println("EMPLOYEE NAME : " + this.employeeName);
		System.out.println("EMPLOYEE SALARY : " + this.salary);
		System.out.println("***************************************");
	}

}
