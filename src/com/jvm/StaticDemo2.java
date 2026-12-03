package com.jvm;

class Demo{
	static {
		System.out.println("static block...");
	}
	
	static final int a= 10;
	static  int b=  20;
}

public class StaticDemo2 {
	
	
	public static void main(String[] args) throws ClassNotFoundException{
//		System.out.println(Demo.class.getClassLoader());
		System.out.println(Demo.a);
		System.out.println(Demo.b);
//		Class.forName("com.jvm.Demo");
		
	}
}
