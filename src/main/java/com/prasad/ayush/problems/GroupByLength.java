package com.prasad.ayush.problems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class GroupByLength {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Input String : ");
		String str = sc.nextLine();
		sc.close();
		groupByLength(str);
	}

//	Question ---> Write a Java program that takes an input string and groups the words into different ArrayLists based on their lengths. Each ArrayList should contain all the words of a particular length.
//
//	Sample_Input ---> a by cat deer eagle flower garden horizon isolated jasmine kingdom lantern mountain nebulae observer painting questions rainforest sapphire tomorrow universe vacation wandering xylophones yellowjackets zookeeper abandonment brainstorming craftsmanship determination enlightenment fortification groundbreaking hypersensitive imagination justification knowledgeable
//
//	Sample Output --->
//		Words of length 1 are [a]
//		Words of length 2 are [by]
//		Words of length 3 are [cat]
//		Words of length 4 are [deer]
//		Words of length 5 are [eagle]
//		Words of length 6 are [flower, garden]
//		Words of length 7 are [horizon, jasmine, kingdom, lantern, nebulae]
//		Words of length 8 are [isolated, mountain, observer, painting, sapphire, tomorrow, universe, vacation]
//		Words of length 9 are [questions, wandering, zookeeper]
//		Words of length 10 are [rainforest, xylophones]
//		Words of length 11 are [abandonment, imagination]
//		Words of length 13 are [yellowjackets, brainstorming, craftsmanship, determination, enlightenment, fortification, justification, knowledgeable]
//		Words of length 14 are [groundbreaking, hypersensitive]
	private static void groupByLength(String str) {
		System.out.println("Inside method");
		String[] words = str.split(" ");
		System.out.println(words.length);
		Map<Integer, List<String>> wordMap = new HashMap<>();
		for (String word : words) {
			wordMap.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
		}
		for (Integer i : wordMap.keySet()) {
			System.out.printf("Words of length %d are %s%n", i, wordMap.get(i));
		}
	}

}
