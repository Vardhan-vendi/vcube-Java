package com.labtasks;


class Animal{
	static {
		System.out.println("animal class ");
	}
	Human obj2; 
	
}

class  Human{
	static {
		System.out.println("human class ");
	}
	Animal obj1;
}


public class IslandOfIsolation {

	
	public static void main(String[] args) {
		Animal o1 = new Animal();
		Human o2 = new Human();
		o1.obj2 = o2;
		o2.obj1 = o1;
		
		o1 = null;
		o2 = null;

	}

}
