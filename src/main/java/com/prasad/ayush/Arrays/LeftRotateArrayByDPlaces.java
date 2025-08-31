package com.prasad.ayush.Arrays;

public class LeftRotateArrayByDPlaces {

	public static void main(String[] args) {
		leftRotateArrayByDPlaces();
	}

	private static void leftRotateArrayByDPlaces() {

		int arr[] = { 1, 2, 3, 4, 5 };
		int d = 3;
		int n = arr.length;
		d = d % n;

////		Brute Force
//		List<Integer> temp = new ArrayList<>();
//		for (int i = 0; i < d; i++) {
//			temp.add(arr[i]);
//		}
//		for (int i = d; i < n; i++) {
//			arr[i - d] = arr[i];
//		}
//		for (int i = n - d; i < n; i++) {
//			arr[i] = temp.get(i - (n - d));
//		}
//		for (int i : arr) {
//			System.out.println(i);
//		}

//		Optimal Solution
		reverse(arr, 0, d - 1); // reverse first d
		reverse(arr, d, n - 1); // reverse remaining n-d
		reverse(arr, 0, n - 1); // reverse entire array
		for (int i : arr) {
			System.out.println(i);
		}
	}

	public static void reverse(int[] arr, int l, int r) {
		while (l < r) {
			int temp = arr[l];
			arr[l] = arr[r];
			arr[r] = temp;
			l++;
			r--;
		}
	}

}
