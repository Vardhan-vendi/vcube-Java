package com.labtasks;

class Student{
	
	static {
		System.out.println("Student class static block");
	}
	void display() {
		System.out.println("Student class...");
	}
}

public class Resolution {

	public static void main(String[] args) {
		System.out.println("Resolution main method..started..");
		Student s = new Student();
		s.display();
	}

}
