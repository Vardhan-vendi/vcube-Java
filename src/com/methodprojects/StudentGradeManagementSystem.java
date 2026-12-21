/*
Scenario
		Create a student grade management system that accepts student details and marks in multiple subjects, calculates the total and average, assigns a grade, and displays the result.
		Requirements
		1. Accept the student's name and roll number.
		2. Accept marks in 8 subjects.
		3. Calculate total marks.
		4. Calculate average marks.
		5. Determine the grade based on the average.
		6. Find the highest and lowest subject marks.
		7. Display the complete student report.
			
			METHODS TO CREATE :
			
			static void getStudentDetails()

			static void getMarks()
			
			static int calculateTotal(int[] marks)
			
			static double calculateAverage(int total, int subjectCount)
			
			static char calculateGrade(double average)
			
			static int findHighest(int[] marks)
			
			static int findLowest(int[] marks)
			
			static void displayReport()
*/

package com.methodprojects;

import java.util.Scanner;

import java.util.List;
import java.util.ArrayList;

enum Subjects {
	Telugu, Hindi, English, Maths, physics, Chemistry, Biology, Social
}

class Student {
	String student_name;
	String roll_number;
	int[] marks = new int[Subjects.values().length];
	int[] lowestMarks;
	int[] highestMarks;
	double total;
	double average;
	char grade;

}

public class StudentGradeManagementSystem {
	static Scanner sc = new Scanner(System.in);

	static List<Student> students = new ArrayList<Student>();

	static void setStudentInfo() {
		Student s = new Student();
		System.out.println("Enter the Student name :");
		s.student_name = sc.nextLine();
		System.out.println("Enter the Roll number :");
		s.roll_number = sc.nextLine();
		setMarks(s);

		students.add(s);

	}

	static String[] getStudentInfo(Student s) {
		return new String[] { s.student_name, s.roll_number };

	}

	static void setMarks(Student s) {

		System.out.println("Enter the marks of " + s.student_name + " : ");

		for (int i = 0; i < Subjects.values().length; i++) {
			System.out.print("Enter the Marks in " + Subjects.values()[i] + ": ");
			s.marks[i] = sc.nextInt();
			System.out.println();
		}

	}

	static void getMarks(int[] marks) {
		System.out.print(" Marks :");
		for (int i = 0; i < marks.length; i++) {
			System.out.print(Subjects.values()[i] + ":" + marks[i] + "\t");
		}
		System.out.println();

	}

	static double calculateTotal(int[] marks) {
		double total = 0;
		for (int i = 0; i < marks.length; i++) {
			total += marks[i];
		}
		return total;
	}

	static double calculateAverage(Student s) {
		return calculateTotal(s.marks) / s.marks.length;
	}

	static char calculateGrade(double average) {
		if (average >= 90) {
			return 'A';
		} else if ((average >= 80) && (average < 90)) {
			return 'B';
		} else if ((average >= 70) && (average < 80)) {
			return 'C';
		} else if ((average >= 60) && (average < 70)) {
			return 'D';
		} else if ((average >= 50) && (average < 60)) {
			return 'E';
		} else {
			return 'F';
		}

	}

	static int[] getHighestMarks(int[] marks) {
		int max_marks = marks[0];
		int pos = 0;
		for (int i = 1; i < marks.length; i++) {
			if (marks[i] > max_marks) {
				max_marks = marks[i];
				pos = i;
			}
		}
		return new int[] { pos, max_marks };

	}

	static int[] getLowestMarks(int[] marks) {
		int min_marks = marks[0];
		int pos = 0;
		for (int i = 1; i < marks.length; i++) {
			if (min_marks > marks[i]) {
				min_marks = marks[i];
				pos = i;
			}
		}
		return new int[] { pos, min_marks };

	}

	static void calculateReport(Student s) {

		s.lowestMarks = getLowestMarks(s.marks);
		s.highestMarks = getHighestMarks(s.marks);
		s.total = calculateTotal(s.marks);
		s.average = calculateAverage(s);
		s.grade = calculateGrade(s.average);

	}

	static void displayReport(Student s) {
		calculateReport(s);
		System.out.println("""
				Student Report:
				~~~~~~~~~~~~~~~
				""");
		System.out.println("Student name  : " + getStudentInfo(s)[0]);
		System.out.println("Roll Number  : " + getStudentInfo(s)[1]);
		getMarks(s.marks);
		System.out.println("highest marks :" + Subjects.values()[s.highestMarks[0]] + ": " + s.highestMarks[1]);
		System.out.println("Lowest marks :" + Subjects.values()[s.lowestMarks[0]] + ": " + s.lowestMarks[1]);
		System.out.println("Total marks : " + s.total);
		System.out.println("Average marks : " + s.average);
		System.out.println("Grade : " + s.grade);

	}

	static void displayStudentMenu() {
		for (int i = 0; i < students.size(); i++) {
			String[] s = getStudentInfo(students.get(i));
			System.out.println(i + ". " + s[0]);

		}

	}

	public static void main(String[] args) {
		int option = 1;
		while (option == 1) {
			System.out.println("Enter the student info");
			setStudentInfo();
			System.out.println("Do you wanna enter other student details,type 1 otherwise 0 ");
			option = sc.nextInt();
			sc.nextLine();

		}

		

		
		

		while(true) {
			System.out.println("""
					Available student
					-----------------
					""");
			
			System.out.println("""
					choose the Options
					-----------------
					1. calculate the total marks
					2. Find Highest marks
					3. Find Lowest marks
					4. Average marks
					5. Display of particular student
					6. Display the Report of all students
					7. exit
					""");
			System.out.println("enter the option :");
			int serviceOption = sc.nextInt();
			displayStudentMenu();
			switch (serviceOption) {

			case 1 -> {
				
				System.out.println("select the student based on number :");
				int i = sc.nextInt();
			
				System.out.println(
						"total marks of " + students.get(i).student_name + ":" + calculateTotal(students.get(i).marks));

			}
			case 2 -> {
				
				System.out.println("select the student based on number :");
				int i = sc.nextInt();
				int[] temp = getHighestMarks(students.get(i).marks);
				System.out.println("highest marks of " + students.get(i).student_name + ":" + Subjects.values()[temp[0]]
						+ ":" + temp[1]);
			}

			case 3 -> {
				
				System.out.println("select the student based on number :");
				int i = sc.nextInt();
				int[] temp = getLowestMarks(students.get(i).marks);
				System.out.println("lowest marks of " + students.get(i).student_name + ":" + Subjects.values()[temp[0]]
						+ ":" + temp[1]);
			}
			case 4 -> {
			
				System.out.println("select the student based on number :");
				int i = sc.nextInt();
				System.out.println(
						"Average of " + students.get(i).student_name + ":" + calculateAverage(students.get(i)));

			}
			case 5 -> {
				
				System.out.println("select the student based on number :");
				int i = sc.nextInt();
				displayReport(students.get(i));
			}
			case 6 -> {
				for (int i = 0; i < students.size(); i++) {
					displayReport(students.get(i));

				}
			
			}
			case 7 ->{
				System.out.println("***** thank you *****");
				return;
			}
			default -> System.out.println("Invalid option. Try again.");
			}
		}

	}

}
