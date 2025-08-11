package com.arrays.nareshit.sorting;

import java.util.Arrays;

public class SelectionSort {
	
	public static void main(String[] args) {
		
		int[] a = new int[] {5, 4, 3, 2, 1};
		int n = a.length;
		System.out.println("array before bubble sort");
		System.out.println(Arrays.toString(a));
		performSelectionSort(a, n);
		System.out.println("array after bubble sort");
		System.out.println(Arrays.toString(a));
		
	}

	private static void performSelectionSort(int[] a, int n) {
		
		for (int i =0; i < n - 1; i++) {
			int minIndex = i;
			for (int j = i+1; j < n; j++) {
				if (a[i] < a[j]) {
					minIndex = j;
				}
			}
			int temp = a[i];
			a[i] = a[minIndex];
			a[minIndex] = temp;
		}
		
	}

}
