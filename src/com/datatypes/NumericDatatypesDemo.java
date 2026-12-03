package com.datatypes;

public class NumericDatatypesDemo {
	byte b;
	short s;
	int i ;
	long l;


	public static void main(String[] args) {
		NumericDatatypesDemo obj = new NumericDatatypesDemo();
		/// default value -->0
		System.out.println(obj.b);// 0
		System.out.println(obj.s); // 0
		System.out.println(obj.i); // 0
		System.out.println(obj.l); // 0
		
		//BYTE
		/// ((num + 2^n-1) ~ 2^n) - 2^n-1
	/// for byte -- ((num + 128) ~ 256) -128
		obj.b = -128;
		System.out.println(obj.b);//-128
		obj.b = (byte)-129; //Type mismatch: cannot convert from int to byte
		System.out.println(obj.b);//127
		obj.b = 127;
		System.out.println(obj.b);//127
		obj.b =(byte) 128; //Type mismatch: cannot convert from int to byte
		System.out.println(obj.b);// -128
		
			obj.s = 32767;
			System.out.println(obj.s);
			
			obj.i = 6476744;
		
			
			// for long till the range of integer  it can store the value to long(implicit type cast)
			// but when range exceeds need to specify the 'L' or 'l'
			obj.l = 88878888888L;
			
			System.out.println(obj.l);
			
			
			
			int x = (int)-10.99;
			System.out.println(x);
			
			
			final int y = 128;
			byte z = (byte)y;
			System.out.println(z);
			
			char m = 'A';
			m++;
			System.out.println(m);
			
			
			int k = 10;
			float f = k;
			System.out.println(f);
			
//			Character c = 'A';
//			Integer n = c;
//			System.out.println(n);
			
			int s = Integer.valueOf(100);
			System.out.println(s);
			Long r = 100l;
			int p = r.intValue();
			System.out.println(p);
	
	}

}
