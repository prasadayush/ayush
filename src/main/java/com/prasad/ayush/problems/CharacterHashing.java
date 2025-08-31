package com.prasad.ayush.problems;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CharacterHashing {

	public static void main(String[] args) {
//		hashingUsingArray();
		hashingUsingMap();
	}

	private static void hashingUsingArray() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the input string:");
		String str = sc.next();
		int[] hash = new int[26];
		for (int i = 0; i < str.length(); i++) {
			hash[str.charAt(i) - 'a'] += 1;
		}

		System.out.println("Enter number of elements for which count is needed:");
		int q = sc.nextInt();
		while (q != 0) {
			char c;
			System.out.println("Enter element for which count is needed:");
			c = sc.next().charAt(0);
			System.out.println("count:" + hash[c - 'a']);
			q--;
		}
		sc.close();
	}

	private static void hashingUsingMap() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the input string:");
		String str = sc.next();
		Map<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			map.put(c, map.getOrDefault(c, 0) + 1);
		}
		System.out.println("Entry set: " + map.entrySet());
		System.out.println("Enter number of elements for which count is needed:");
		int q = sc.nextInt();
		while (q != 0) {
			char c;
			System.out.println("Enter element for which count is needed:");
			c = sc.next().charAt(0);
			System.out.println("count:" + map.get(c));
			q--;
		}
		sc.close();
	}
}
