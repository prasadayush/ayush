package com.prasad.ayush.Arrays;

import java.util.ArrayList;
import java.util.List;

public class MoveZerosToEnd {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 0, 0, 4, 0, 5, 0, 6, 0, 0 };

////	Brute Force
//		List<Integer> tempList = new ArrayList<>();
//		for (int i : arr) {
//			if (i > 0) {
//				tempList.add(i);
//			}
//		}
//
//		for (int i = 0; i < tempList.size(); i++) {
//			arr[i] = tempList.get(i);
//		}
//		for (int i = tempList.size(); i < arr.length - 1; i++) {
//			arr[i] = 0;
//		}
//		for (int i = 0; i < arr.length; i++) {
//			System.out.print(arr[i] + " ");
//		}

//		Optimal solution - 2 pointer
		int j = -1; // zero element index
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0) {
				j = i;
				break;
			}
		}

		if (j == -1)
			System.out.println("No non zero elements");
		for (int i = j + 1; i < arr.length; i++) {
			if (arr[i] != 0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
