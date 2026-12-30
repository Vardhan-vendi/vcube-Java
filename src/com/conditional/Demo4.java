package com.conditional;

import java.util.Scanner;

/*
 * 2. Student Grading System: Take marks (0–100) as input and assign a grade:
        • 90–100: Grade A
        • 80–89: Grade B
        • 70–79: Grade C
        • 60–69: Grade D
        • Below 60: Fail
        • Also handle invalid input
          (less than 0 or greater than 100).
 */

public class Demo4 {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter the marks... : ");
			
			int marks = sc.nextInt();
			
			if(marks < 0 || marks > 100) {
				System.err.println("invalild marks....");
			}else if(marks >= 90){
				System.out.println(" you got 'A' ");
				
			}else if(marks >= 80){
				System.out.println(" you got 'B' ");
				
			}else if(marks >=70){
				System.out.println(" you got 'C' ");
				
			}else if(marks >=60){
				System.out.println(" you got 'D' ");
				
			}else{
				System.out.println(" you are fail  ");
				
			}
			
			sc.close();
			
		}
	
	
}
