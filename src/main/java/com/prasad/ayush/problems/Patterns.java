package com.prasad.ayush.problems;

import java.util.Scanner;

public class Patterns {

	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter loop count : ");
//		int n = sc.nextInt();
//		sc.close();
		int n = 5;
		pattern1(n);
		pattern2(n);
		pattern3(n);
		pattern4(n);
		pattern5(n);
		pattern6(n);
		pattern7(n);
		pattern8(n);
		pattern9(n);
		pattern10(n);
		pattern11(n);
		pattern12(n);
		pattern13(n);
		pattern14(n);
		pattern15(n);
		pattern16(n);
		pattern17(n);
	}

	public static void pattern1(int n) {
		System.out.println("Printing pattern 1");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	public static void pattern2(int n) {
		System.out.println("Printing pattern 2");
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	public static void pattern3(int n) {
		System.out.println("Printing pattern 3");
		for (int i = 0; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}

	public static void pattern4(int n) {
		System.out.println("Printing pattern 4");
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(i);
			}
			System.out.println();
		}
	}

	public static void pattern5(int n) {
		System.out.println("Printing pattern 5");
		for (int i = 1; i <= n; i++) {
			for (int j = 0; j < n - i + 1; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	public static void pattern6(int n) {
		System.out.println("Printing pattern 6");
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n - i + 1; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}

	public static void pattern7(int n) {
		System.out.println("Printing pattern 7");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				System.out.print(" ");
			}
			for (int j = 0; j < 2 * i + 1; j++) {
				System.out.print("*");
			}
			for (int j = 0; j < n - i - 1; j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}

	public static void pattern8(int n) {
		System.out.println("Printing pattern 8");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			for (int j = 0; j < 2 * n - 2 * i - 1; j++) {
				System.out.print("*");
			}
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}

	public static void pattern9(int n) {
		System.out.println("Printing pattern 9");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				System.out.print(" ");
			}
			for (int j = 0; j < 2 * i + 1; j++) {
				System.out.print("*");
			}
			for (int j = 0; j < n - i - 1; j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			for (int j = 0; j < 2 * n - 2 * i - 1; j++) {
				System.out.print("*");
			}
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}

	public static void pattern10(int n) {
		System.out.println("Printing pattern 10");
		for (int i = 1; i <= 2 * n - 1; i++) {
			int stars = i;
			if (i > n) {
				stars = 2 * n - i;
			}
			for (int j = 1; j <= stars; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	public static void pattern11(int n) {
		System.out.println("Printing pattern 11");
		int start = 1;
		for (int i = 0; i < n; i++) {
			start = i % 2 == 0 ? 1 : 0;
			for (int j = 0; j <= i; j++) {
				System.out.print(start);
				start = 1 - start;
			}
			System.out.println();
		}
	}

	public static void pattern12(int n) {
		System.out.println("Printing pattern 12");
		int space = 2 * (n - 1);
		for (int i = 1; i <= n; i++) {
			// numbers
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			// space
			for (int j = 0; j < space; j++) {
				System.out.print(" ");
			}
			// numbers
			for (int j = i; j >= 1; j--) {
				System.out.print(j);
			}
			System.out.println();
			space -= 2;
		}
	}

	public static void pattern13(int n) {
		System.out.println("Printing pattern 13");
		int num = 1;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(num);
				System.out.print(" ");
				num++;
			}
			System.out.println();
		}
	}

	public static void pattern14(int n) {
		System.out.println("Printing pattern 14");
		for (int i = 1; i <= n; i++) {
			for (char c = 'A'; c < 'A' + i; c++) {
				System.out.print(c);
			}
			System.out.println();
		}
	}

	public static void pattern15(int n) {
		System.out.println("Printing pattern 15");
		for (int i = 0; i < n; i++) {
			for (char c = 'A'; c <= 'A' + (n - i - 1); c++) {
				System.out.print(c);
			}
			System.out.println();
		}
	}

	public static void pattern16(int n) {
		System.out.println("Printing pattern 16");
		char c = 'A';
		for (int i = 0; i < n; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print(c);
			}
			c++;
			System.out.println();
		}
	}

	public static void pattern17(int n) {
		System.out.println("Printing pattern 17");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				System.out.print(" ");
			}
			char ch = 'A';
			int breakpoint = (2 * i + 1) / 2;
			for (int j = 0; j < 2 * i + 1; j++) {
				System.out.print(ch);
				if (j <= breakpoint) {
					ch++;
				} else {
					ch--;
				}
			}
			for (int j = 0; j < n - i - 1; j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}

}
