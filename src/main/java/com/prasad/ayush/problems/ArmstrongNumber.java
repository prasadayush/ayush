package com.prasad.ayush.problems;

public class ArmstrongNumber {
	// if sum of cubes of all digits of a number is equal to the actual number then
	// its called Armstrong number.
	public static void main(String[] args) {
		int n = 153;
		int dupN = n;
		int sum = 0;
		while (n > 0) {
			int lastDigit = n % 10;
			sum = sum + (lastDigit * lastDigit * lastDigit);
			n = n / 10;
		}
		System.out.println(sum == dupN);
	}

}
