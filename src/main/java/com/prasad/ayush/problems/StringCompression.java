package com.prasad.ayush.problems;

import java.util.LinkedHashMap;
import java.util.Map;

//Write a Java method to perform basic string compression by counting the total frequency of each character in the string. 
//The compressed string should be constructed by appending each unique character (in the order of its first occurrence) followed by its count.
//For example:
//
//Input: "abcdabcd" → Output: "a2b2c2d2"
//
//Input: "aabcccccaaa" → Output: "a5b1c5"
//
//Input: "aaabb" → Output: "a3b2"
//
//If the compressed string is not smaller than the original string, return the original string instead.

public class StringCompression {

	public static String compress(String str) {
		if (str == null || str.isEmpty()) {
			return str;
		}

		Map<Character, Integer> freqMap = new LinkedHashMap<>();

		for (char c : str.toCharArray()) {
			freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
		}

		StringBuilder compressed = new StringBuilder();
		for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
			compressed.append(entry.getKey()).append(entry.getValue());
		}
		System.out.println("Compressed string ---> " + compressed);
		return compressed.length() < str.length() ? compressed.toString() : str;
	}

	public static void main(String[] args) {
		System.out.println(compress("abcdabcd"));
		System.out.println(compress("aabcccccaaa"));
		System.out.println(compress("aaabb"));
		System.out.println(compress("abc"));
	}
}
