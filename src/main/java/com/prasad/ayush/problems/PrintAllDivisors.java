package com.prasad.ayush.problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PrintAllDivisors {

	public static void main(String[] args) {
		int n = 11;
//		for (int i = 1; i <= n; i++) {
//			if (n % i == 0) {
//				System.out.println(i);
//			}
//		}
		List<Integer> list = new ArrayList<>();
		for (int i = 1; i * i <= n; i++) {
			if (n % i == 0) {
				list.add(i);
				if (n / i != i) {
					list.add(n / i);
				}
			}
		}
		if (list.size() == 2) {
			System.out.println("Prime number");
		}
		Collections.sort(list);
		System.out.println(list);
	}

}
