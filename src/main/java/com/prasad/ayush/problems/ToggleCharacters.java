package com.prasad.ayush.problems;

import java.util.Scanner;
import java.util.stream.Collectors;

public class ToggleCharacters {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Input String : ");
		String str = sc.next();
		sc.close();
		toggleCharacters(str);
	}

//	Question ---> Write a Java program to toggle the characters of a string. Every lowercase letter in the string should be converted to uppercase, and every uppercase letter should be converted to lowercase. Non-alphabetic characters should remain unchanged.
//
//	Sample Input ---> HeLLo WoRLd!
//
//	Sample Output ---> hEllO wOrlD!
	private static void toggleCharacters(String str) {
		StringBuilder result = new StringBuilder();

		for (char ch : str.toCharArray()) {
			if (Character.isUpperCase(ch)) {
				result.append(Character.toLowerCase(ch));
			} else if (Character.isLowerCase(ch)) {
				result.append(Character.toUpperCase(ch));
			} else {
				result.append(ch);
			}
		}

		System.out.println(result.toString());
	}
}
