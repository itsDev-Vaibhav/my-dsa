package com.arrays.nareshit;

import java.util.Arrays;

public class ReverseArraysSwappingElement {
	
	public static void main(String[] args) {
		int [] a = new int[]{4, 5, 7, 8, 2};
		int n = a.length;
		System.out.println(Arrays.toString(a));
		for (int i = 0; i < n/2; i++) {
			int temp = a[i];
			a[i] = a[n - i -1];
			a[n - i -1] = temp;
		}
		System.out.println(Arrays.toString(a));
	}

}
