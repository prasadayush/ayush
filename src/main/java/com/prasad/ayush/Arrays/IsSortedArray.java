package com.prasad.ayush.Arrays;

public class IsSortedArray {

	public static void main(String[] args) {
		isSortedArray();
	}

	private static void isSortedArray() {
		int arr[] = { 1, 2, 3, 4, 5 };
		boolean isSorted = true;
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] > arr[i + 1]) {
				isSorted = false;
				break;
			}
		}
		System.out.println(isSorted);
	}

}
