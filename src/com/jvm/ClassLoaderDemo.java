package com.jvm;

public class ClassLoaderDemo {

	public static void main(String[] args) throws ClassNotFoundException{
		Class<?> c = Student.class;
		System.out.println(c.getName());
		System.out.println(c.getPackageName());
		
		
//		when a class is loaded by bootstrap class loader , it produce the 'null'
		System.out.println(String.class.getClassLoader());
		
//		produce the nullPointerExcepion , it is the parent class
//		System.out.println(String.class.getClassLoader().getParent());
		
		System.out.println(Student.class.getClassLoader());
		System.out.println(Student.class.getClassLoader().getParent());
		System.out.println(Student.class.getClassLoader().getParent().getParent());
		Class.forName("com.mysql.cj.jdbc.Driver");
		
	}

}


class Student{
	int id = 101;
	void display() {
		System.out.println("Student class");
	}
}