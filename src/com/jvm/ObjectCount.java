package com.jvm;


//  wrt a program to count number of object
public class ObjectCount {
	static ObjectCount obj = new ObjectCount();
	
	static  int count  ;
	
	static {
		System.out.println("static");
		System.out.println("current number of object :" + count);
	}
	
	{ 
		count++;
		System.out.println("current number of objects :" + count);
		
	}

	void main(String[] args) {
		
		ObjectCount obj = new ObjectCount();
		
	    new ObjectCount();
		
		

	}

}
