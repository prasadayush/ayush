package com.prasad.ayush.problems;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class NumberHashing {

	public static void main(String[] args) {
//		hashingUsingArray();
		hashingUsingMap();
	}

	private static void hashingUsingArray() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of elements in array:");
		int n;
		n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter elements in the array:");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		int hash[] = new int[13];
		for (int i = 0; i < n; i++) {
			hash[arr[i]] += 1;
		}
		System.out.println("Enter number of elements for which count is needed:");
		int q = sc.nextInt();
		while (q != 0) {
			int num;
			System.out.println("Enter element for which count is needed:");
			num = sc.nextInt();
			System.out.println("count:" + hash[num]);
			q--;
		}
		sc.close();
	}

	private static void hashingUsingMap() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of elements in array:");
		int n;
		n = sc.nextInt();
		Map<Integer, Integer> map = new HashMap<>();

		System.out.println("Enter elements in the array:");
		for (int i = 0; i < n; i++) {
			int num = sc.nextInt();
			map.put(num, map.getOrDefault(num, 0) + 1);
		}
		System.out.println("Enter number of elements for which count is needed:");
		int q = sc.nextInt();
		while (q != 0) {
			int num;
			System.out.println("Enter element for which count is needed:");
			num = sc.nextInt();
			System.out.println("count:" + map.get(num));
			q--;
		}
		sc.close();
	}

}
