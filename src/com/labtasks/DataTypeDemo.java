package com.labtasks;

public class DataTypeDemo {
	Byte b;
	Short s;
	Integer i;
	Long l;
	Float f;
	Double d;
	Character c;
	Boolean boo;
	

	public static void main(String[] args) {
		DataTypeDemo dt = new DataTypeDemo();
		
		dt.b = 100;
		dt.s = 200;
		dt.i = 300;
		dt.l = 400L;
		
		int a = dt.i;//auto unboxing
		
		System.out.println(a);
	}

}
