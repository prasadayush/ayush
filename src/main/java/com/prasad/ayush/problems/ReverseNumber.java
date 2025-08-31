package com.prasad.ayush.problems;

public class ReverseNumber {

	public static void main(String[] args) {
		int n = 1234;
		int reverseNum = 0;
		while (n > 0) {
			int lastDigit = n % 10;
			reverseNum = reverseNum * 10 + lastDigit;
			n = n / 10;
		}
		System.out.println(reverseNum);
	}

}
