package com.dsa;

import java.util.Scanner;

/// character to string : 2 ways -->
/// Character.toString(char) -->String.valueOf(char)

public class VowelsInString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String line = sc.nextLine();

		for (int i = 0; i < line.length(); i++) {
			if (Character.toString(line.charAt(i)).equalsIgnoreCase("a")
					|| String.valueOf(line.charAt(i)).equalsIgnoreCase("e")
					|| String.valueOf(line.charAt(i)).equalsIgnoreCase("i")
					|| String.valueOf(line.charAt(i)).equalsIgnoreCase("o")
					|| String.valueOf(line.charAt(i)).equalsIgnoreCase("u")) {
				System.out.println("vowel at " + (i + 1) + " i.e; " + line.charAt(i));
			}

		}

	}

}
