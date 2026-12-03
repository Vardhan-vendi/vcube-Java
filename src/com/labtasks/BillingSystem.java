package com.labtasks;

public class BillingSystem {
	
	byte itemCount = 4 ;
	double itemPrice = 20.75;
	int discount = 10;
	char grade = 'A';
	public static void main(String[] args) {
		BillingSystem b = new BillingSystem();
		double extra_discount = b.discount;//widening --implicit
		double  total_price = b.itemCount * b.itemPrice;
		
		double final_bill = (total_price) - (total_price * extra_discount/100);
		
		int rounded_bill = (int) final_bill;//explicit
		
		System.out.println(final_bill);
		System.out.println();
		System.out.println(final_bill);
		System.out.println(2* 10.09);
		
 		

	}

}
