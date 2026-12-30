package com.conditional;

///1. Uppercase Character: Check whether the entered character is an uppercase English alphabet letter.
///2. Lowercase Character: Check whether the entered character is a lowercase English alphabet letter.
///3. Alphabet Check: Check whether an entered character is an English alphabet letter.
/// 4.  Vowel or Consonant: Accept an English alphabet character and identify whether it is a vowel or consonant.


import java.util.Scanner;
public class Demo2 {
	public static boolean isUpper(char ch) {
		
//		return ch<='A' && ch>='B' ;
		return ch >=65 && ch <= 90;
	}
	
	public static boolean isLower(char ch) {
	//  return ch>='a' && ch <='z';
		return ch >=97 && ch<=122;
	}
	
	public static boolean isVowel(char ch){
		return ch =='a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'|| ch =='A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
	}
	
	
	public static void main(String[] args ) {
		Scanner sc = new Scanner(System.in);
		System.out.print("please enter the character : ");
		char ch= sc.nextLine().charAt(0);
		
		if(isUpper(ch)) {
			System.err.println(ch + " is UPPER CASE..!");
		}
		
		if(isLower(ch)) {
			System.err.println(ch + " is LOWER CASE..!");
		}
		
		if(isUpper(ch) || isLower(ch)) {
			System.err.println(ch + " is ENGLISH ALPHABET..!");
		}
		
		
		if(!(isUpper(ch) || isLower(ch))) {
			System.err.println(ch + " is not a ENGLISH ALPHABET..!");
		}
		if(isVowel(ch)) {
			System.err.println(ch + " is a VOWEL...!");
		}
		if(!isVowel(ch)) {
			System.err.println(ch + " is a CONSONENT...!");
		}
		
		sc.close();
	}
}
