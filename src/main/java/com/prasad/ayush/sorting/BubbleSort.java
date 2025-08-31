package com.prasad.ayush.sorting;

import java.util.Scanner;

public class BubbleSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of array to be sorted : ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		for (int i = 0; i < n; i++) {
			System.out.print("Enter element at position " + i + " -----> ");
			arr[i] = sc.nextInt();
		}
		bubbleSort(arr, n);
		System.out.print("Sorted array ---------> ");
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}
		sc.close();
	}

	private static void bubbleSort(int[] arr, int n) {
		for (int i = n - 1; i >= 1; i--) {
			int swapCount = 0;
			for (int j = 0; j <= i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swapCount += 1;
				}
			}
			if (swapCount == 0) {
				System.out.println("Swap count -------> " + swapCount);
				break;
			}

		}
	}

}
