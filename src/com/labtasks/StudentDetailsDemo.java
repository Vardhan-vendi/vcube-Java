package com.labtasks;

public class StudentDetailsDemo {
	String name ;
	String rollno;
	int batch ;
	long mobile;
	String collegeName;
	
	static void setStudent() {
		StudentDetailsDemo obj = new StudentDetailsDemo();
		obj.name = "vendi vardhan babu";
		obj.rollno = "24jnf00087";
		obj.batch=81 ;
		obj.mobile= 9100397713L;
		obj.collegeName= "SVCN";
		obj.showStudent(obj);
		
	}
	
	void showStudent(StudentDetailsDemo obj) {
		System.out.println("Student details........."+
				"\n Name--->" + obj.name +
				"\n roll--->" +obj.rollno +
				"\n batch--->" +obj.batch+
				"\n mobile--->" +obj.mobile+
				"\n college--->" +obj.collegeName
				);
		
	}

	public static void main(String[] args) {
		
setStudent();
	}

}
