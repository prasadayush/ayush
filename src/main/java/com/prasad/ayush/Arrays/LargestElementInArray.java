package com.prasad.ayush.Arrays;

public class LargestElementInArray {

	public static void main(String[] args) {
		largestElementInArray();
	}
	
	static void largestElementInArray() {
		int[] arr = { 1, 4, 2, 6, 4 };
		int largest = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				largest = arr[i];
			}
		}
		System.out.println(largest);
	}

}
