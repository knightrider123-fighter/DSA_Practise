 package com.recursion;

import java.util.Arrays;

public class basicRecursion {
	public static void main(String[] args) {
		printNto1(4);
		System.out.println();
		print1toN(4);
		System.out.println();
		System.out.println("The factorial of the number is 6  " + factoralOfNumber(6));
		System.out.println("The sum if N  number where N is 6 " + sumOfNNumbers(6));
		System.out.println("The Fibonacci of the numeber is Nth 6th term is " + fibonacciOfNumber(6));
		int arr[] = { 1, 2, 3, 4, 5 };
		System.out.println(
				"Checking the given array is Sorted  " + Arrays.toString(arr) + " " + isArraySorted(arr, arr.length));
		System.out.println("Binary Search in array is we will get index  " + binarySearch(arr, 5, 0, arr.length - 1));
		System.out.println();
	}

	// Binary Search in array
	public static int binarySearch(int[] arr, int target, int start, int end) {
		if (start <= end) {
			int mid = start + (end - start) / 2;
			if (arr[mid] == target) {
				return mid;
			}
			if (arr[mid] > target) {
				return binarySearch(arr, target, start, mid - 1);
			} else {
				return binarySearch(arr, target, mid + 1, end);
			}
		}
		return -1;
	}

	// Check if array is sorted or not
	public static boolean isArraySorted(int[] arr, int n) {
		if (n == 0 || n == 1) {
			return true;
		}

		return arr[n - 1] >= arr[n - 2] && isArraySorted(arr, n - 1);
	}

	// Fibonacci numbers
	public static int fibonacciOfNumber(int n) {
		if (n == 0 || n == 1) {
			return n;
		}

		return fibonacciOfNumber(n - 1) + fibonacciOfNumber(n - 2);
	}

	// Sum of N number using recursion
	public static int sumOfNNumbers(int n) {
		if (n == 0) {
			return 0;
		}
		if (n == 1) {
			return 1;
		}

		return n + sumOfNNumbers(n - 1);
	}

	// Factorial of the number
	public static int factoralOfNumber(int n) {
		if (n == 1 || n == 0) {
			return 1;
		}

		return n * factoralOfNumber(n - 1);
	}

	// Print number from 1 to n
	public static void print1toN(int n) {
		if (n == 1) {
			System.out.print(n + " ");
			return;
		}
		printNto1(n - 1);
		System.out.print(n + " ");
	}

	// Print number from n to 1
	public static void printNto1(int n) {
		if (n == 1) {
			System.out.print(n + " ");
			return;
		}
		System.out.print(n + " ");
		printNto1(n - 1);
	}

}
