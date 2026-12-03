package com.labtasks;
import java.math.BigInteger;
import java.math.BigDecimal;

public class BigDataTypes {
	static void bigInteger() {
		BigInteger bi1 = new BigInteger("100");
		BigInteger bi2 = new BigInteger("200");
		BigInteger bi3 = new BigInteger("200");
		System.out.println(bi3);
		
		BigInteger sum = bi1.add(bi2);
		BigInteger sub = bi1.subtract(bi2);
		BigInteger mul = bi1.multiply(bi2);
		BigInteger div = bi2.divide(bi1);
		BigInteger rem = bi2.remainder(bi1);
		
		System.out.println("sum :" + sum);
		System.out.println("sub :" + sub);
		System.out.println("mul :" + mul);
		System.out.println("div :" + div);
		System.out.println("rem :" + rem);

	}
	static void bigDecimal() {
		BigDecimal bi1 = new BigDecimal("100");
		BigDecimal bi2 = new BigDecimal("200");
		BigDecimal bi3 = new BigDecimal("200");
		System.out.println(bi3);
		
		BigDecimal sum = bi1.add(bi2);
		BigDecimal sub = bi1.subtract(bi2);
		BigDecimal mul = bi1.multiply(bi2);
		BigDecimal div = bi2.divide(bi1);
		BigDecimal rem = bi2.remainder(bi1);
		
		System.out.println("sum :" + sum);
		System.out.println("sub :" + sub);
		System.out.println("mul :" + mul);
		System.out.println("div :" + div);
		System.out.println("rem :" + rem);

	}

	public static void main(String[] args) {
		
	}

}
