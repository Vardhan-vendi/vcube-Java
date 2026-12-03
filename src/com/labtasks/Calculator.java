package com.labtasks;

class CalMethod{
	
	 static int add(int a, int b) {
		return a+b;
	}
	static int sub(int a, int b) {
		return a-b;
	}
	static int mul(int a, int b) {
		return a*b;
	}
	static int div(int a, int b) {
		return a/b;
	}
	
}

public class Calculator {
	int a = 10;
	int b = 5;
	public static void main(String[] args) {
		Calculator obj = new Calculator();
		System.out.println(CalMethod.add(obj.a, obj.b));
		System.out.println(CalMethod.sub(obj.a, obj.b));
		System.out.println(CalMethod.mul(obj.a, obj.b));
		System.out.println(CalMethod.div(obj.a, obj.b));
		

	}

}

