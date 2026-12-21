package com.constructors;
class Task{
	protected Task(int x){
		System.out.println("Task");
	}
}

class DemoClass extends Task{
	public DemoClass(){
		super(9);
		System.out.println("Demo");
	}
}

public class AccessModifier extends DemoClass {
	
	public AccessModifier(){
		System.out.println("public");
	}
	public static void main(String[] args) {
		new AccessModifier();
	}

}
