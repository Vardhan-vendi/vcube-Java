package com.jvm;

class MainMethodDemo {

	/// 1. public is accessible any where
	 void main() {
		System.out.println("main method started");

	}
	 void main(String[] args) {
		System.out.println("main 1");
		
	}
	 void main(int[] a) {
		 System.out.println("main int method");
	 }
	 
	
	
	/// 2. private is declarable but java launcher can not access
	/// The method main(String[]) from the type MainMethodDemo is never used locally
//	private static void main(String[] args) {
//		System.out.println("main method started");
//
//	}
	
	

}

class Demo1 extends MainMethodDemo {
	
	void main(String[] args) {
		System.out.println("main child");
	}
}
