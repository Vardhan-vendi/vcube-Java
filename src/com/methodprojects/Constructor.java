package com.methodprojects;

public class Constructor {

	static int id ;
	
	int a = 'a'+'A';
	Constructor(){
		this.id = id+1;
	}
	public static void main(String[] args) {
		Constructor c = new Constructor();
		Constructor c1 = new Constructor();
		System.out.println(c1.a);
		
		
	}

}
