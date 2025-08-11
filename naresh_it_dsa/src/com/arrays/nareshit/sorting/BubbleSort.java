package com.arrays.nareshit.sorting;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int[] a = new int[] {5, 4, 3, 2, 1};
		int n = a.length;
		System.out.println("array before bubble sort");
		System.out.println(Arrays.toString(a));
		performBubbleSort(a, n);
		System.out.println("array after bubble sort");
		System.out.println(Arrays.toString(a));
	}

	private static void performBubbleSort(int[] a, int n) {
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}
			}
		}
	}
}
