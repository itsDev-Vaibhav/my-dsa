package com.arrays.nareshit.sorting;

import java.util.Arrays;

public class BubbleSort_P2 {

	public static void main(String[] args) {
		
		int[] a = new int[] {1,2,3,4,5};
		int n = a.length;
		System.out.println("array before bubble sort");
		System.out.println(Arrays.toString(a));
		performBubbleSort(a, n);
		System.out.println("array after bubble sort");
		System.out.println(Arrays.toString(a));

	}

	private static void performBubbleSort(int[] a, int n) {
		boolean swapped = false;
		for (int i = 0; i < n - 1; i++) {
			System.out.println("i :: " +i);
			swapped = false;
			for (int j = 0; j < n - i - 1; j++) {
				if (a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					swapped = true;
				}
			}
			if(!swapped) {
				break;
			}
			
		}
		
	}

}
