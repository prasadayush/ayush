package com.prasad.ayush.problems;

public class Recursion {

	public static void main(String[] args) {
		int n = 7;
//		f(1, n);
//		f1(1, n);
//		f2(n, n);
//		backtrack1toN(n, n);
//		backtrackNto1(1, n);
//		parameterizedSum(n, 0);
//		System.out.println(functionalSum(n));
//		System.out.println(factorial(n));

//		//reverse array
//		int[] arr = { 1, 2, 3, 4, 5 };
//		reverseArr(0, arr, n);
//		for(int i = 0; i < n; i++) {
//			System.out.println(arr[i]);
//		}
//		System.out.println(checkPalindrome("markram", 0));

		System.out.println(fibonacci(n));
	}

	static void f(int i, int n) {
		if (i > n)
			return;
		System.out.println("Ayush");
		f(i + 1, n);
	}

	static void f1(int i, int n) {
		if (i > n)
			return;
		System.out.println(i);
		f1(i + 1, n);
	}

	static void f2(int i, int n) {
		if (i < 1)
			return;
		System.out.println(i);
		f2(i - 1, n);
	}

	static void backtrack1toN(int i, int n) {
		if (i < 1) {
			return;
		}
		System.out.println("function called with i = " + i);
		backtrack1toN(i - 1, n);
		System.out.println("printing value");
		System.out.println(i);
	}

	static void backtrackNto1(int i, int n) {
		if (i > n) {
			return;
		}
		System.out.println("function called with i = " + i);
		backtrackNto1(i + 1, n);
		System.out.println("printing value");
		System.out.println(i);
	}

	static void parameterizedSum(int i, int sum) {
		if (i < 1) {
			System.out.println(sum);
			return;
		}
		parameterizedSum(i - 1, sum + i);
	}

	static int functionalSum(int n) {
		if (n == 0) {
			return 0;
		}
		return n + functionalSum(n - 1);
	}

	static int factorial(int n) {
		if (n == 1) {
			return 1;
		}
		return n * factorial(n - 1);
	}

	static void reverseArr(int i, int[] arr, int n) {
		if (i >= n / 2)
			return;
		int temp = arr[i];
		arr[i] = arr[n - i - 1];
		arr[n - i - 1] = temp;
		reverseArr(i + 1, arr, n);
	}

	static boolean checkPalindrome(String s, int i) {
		if (i >= s.length() / 2)
			return true;
		if (s.charAt(i) != s.charAt(s.length() - i - 1)) {
			return false;
		}
		return checkPalindrome(s, i + 1);
	}

	static int fibonacci(int n) {
		if (n <= 1)
			return n;
		return fibonacci(n - 1) + fibonacci(n - 2);
	}
}
