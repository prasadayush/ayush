package com.prasad.ayush.Arrays;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromSortedArray {

	public static void main(String[] args) {
		removeDuplicatesFromSortedArray();
	}

	private static void removeDuplicatesFromSortedArray() {
		int[] arr = { 1, 1, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5 };

		// brute force
		Set<Integer> set = new HashSet<>();
		for (int i : arr) {
			set.add(i);
		}
		System.out.println(set);

		// optimal
		int i = 0;
		for (int j = 0; j < arr.length; j++) {
			if (arr[j] != arr[i]) {
				arr[i + 1] = arr[j];
				i++;
			}
		}
		System.out.println(i + 1);
	}
}
