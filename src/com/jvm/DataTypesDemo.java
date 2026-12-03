package com.jvm;

public class DataTypesDemo {
		
	public static void main(String[] args) {
		/// BYTE
		//until the range of byte ,it implicitly stores the integer literals.
		byte  b = 100;
		System.out.println("byte with in range : "+ b);
		
		// if exceeded ,it gives the type mismatch compilation error.
		// but even if i wanna store in the byte , i need to explicitly specify the cast 
		// It only stores the lower 8 bits in 2's signed compliment pattern only 
		byte b1 =(byte)130;
		System.out.println("byte out of range : "+ b1);
		//WIDENING VALID statements
		
		short bs = b;
		System.out.println("byte to short : "+ bs);
		int bi = b;
		System.out.println("byte to int : "+ bs);
		long bl = b;
		System.out.println("byte to long : "+ bl);
		float bf = b;
		System.out.println("byte to float : "+ bf);
		double bd = b;
		System.out.println("byte to double : "+ bd);
		
		/// SHORT 
		// until the range of short ,it implicitly stores the integer literals.
		short s = 1000;
		System.out.println("short with in range:"+ s);
		//if we store out of range, gives compilation error
		// if insists, we need to explicitly specify the type
		// it stores the lower 16 bit in 2's signed compliment pattern
		//short s1 = 33000;//compliation error
		short s1 = (short)33000;
		System.out.println("short out of range : "+ s1);
		
		// short type data are directly converted to int,long,float,double
		
		
		///integer
		// until the range, it stores in the int type
		int i = 100000;
		System.out.println("int with in range:"+ i);
		//if exceeded ,it give integer out of range error not type miss match error
		int i1 = (int)1000000000;
	}

}
