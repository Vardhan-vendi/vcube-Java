package com.methodprojects;

public class CalculatorTwo {

	int add(int a,int b) {
		return a+b;
	}
	int sub(int a,int b) {
		return a-b;
	}
	int mul(int a,int b) {
		return a*b;
	}
	int div(int a,int b) {
		return a/b;
	}
	int rem(int a,int b) {
		return a%b;
	}
	
	void main(String[] args) {
		
		System.out.println("main method started...");
		
		int add = add(10,20);
		int sub = sub(add,20);
		int mul = mul(sub,20);
		int div = div(mul,20);
		int rem = rem(div,20);
				System.out.println("ADD :"+ add);
		System.out.println("SUB :"+ sub);
		System.out.println("MUL :"+ mul);
		System.out.println("DIV :"+ div);
		System.out.println("REM :"+ rem);
		System.out.println("main method ended");
		
	}

}
