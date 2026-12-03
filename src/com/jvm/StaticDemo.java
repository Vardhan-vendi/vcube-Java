package com.jvm;


class ForName{
	static {
		System.out.println("For name Block");
	}
}

public class StaticDemo {
	static int a ;
	static {
		
		System.out.println("static block 1 --->"+ a);
		
	}
	
	
	static {
		System.out.println("static block 2 --->"+ a);
	}
	
	public static void main(String[] args) throws ClassNotFoundException{
	
		System.out.println("main block     --->"+ a);
	
		System.out.println(Class.forName("com.jvm.ForName",false ,ForName.class.getClassLoader()));
		System.out.println(ForName.class.getClassLoader());
	
	}

}
