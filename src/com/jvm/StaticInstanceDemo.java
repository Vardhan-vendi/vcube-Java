package com.jvm;

public class StaticInstanceDemo {
	
	{
		System.out.println("Instance block-1");
	}
	
	
	{
		System.out.println("Instance block-2");
	}
	
	
	static{
		System.out.println("static block-1");
		
		
	}
	
	
	static{
//	 task 2
		System.out.println("static block-2");
		StaticInstanceDemo obj = new StaticInstanceDemo();
//		obj. method1();
		obj. method2();
		obj. method3();
		obj. method4();
		
	}
	
	
	
	
	public static void main(String[] args) {
//		task1
		
		StaticInstanceDemo obj = new StaticInstanceDemo();
	
		obj. method1();
//		obj. method2();
//		obj. method3();
//		obj. method4();
		
//		task2
		
		
		
	}
	
	
	
	
	void method1() {
		System.out.println("method 1");
		
	}
	
	
	void method2() {
		System.out.println("method 2");
	
	}
	
	
	void method3() {
		System.out.println("method 3");
		
	}
	
	
	void method4() {
		System.out.println("method 4");
		
	}
	

}
