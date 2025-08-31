package com.prasad.ayush.Arrays;

public class SecondLargestElementInArray {
	public static void main(String[] args) {
		secondLargestElementInArray();
	}

	private static void secondLargestElementInArray() {
		int[] arr = { 1, 2, 2, 6, 4 };

//		//brute force
//		int largest = arr[0];
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] > largest) {
//				largest = arr[i];
//			}
//		}
//		int secondLargest = Integer.MIN_VALUE;
//		for (int i = 0; i < arr.length; i++) {
//			if (arr[i] == largest || arr[i] < secondLargest) {
//				continue;
//			} else {
//				secondLargest = arr[i];
//			}
//		}
//		System.out.println(secondLargest);

		// optimal
		int largest = arr[0];
		int secondLargest = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] < largest && arr[i] > secondLargest) {
				secondLargest = arr[i];
			}
		}
		System.out.println(secondLargest);
	}

}
