package com.prasad.ayush.Arrays;

public class SecondSmallestElementInArray {

	public static void main(String[] args) {
		secondSmallestElementInArray();
	}

	private static void secondSmallestElementInArray() {
		int[] arr = { 1, 2, 2, 6, 4 };
		int smallest = arr[0];
		int secondSmallest = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < smallest) {
				secondSmallest = smallest;
				smallest = arr[i];
			} else if (arr[i] != smallest && arr[i] < secondSmallest) {
				secondSmallest = arr[i];
			}
		}
		System.out.println(secondSmallest);
	}
}
