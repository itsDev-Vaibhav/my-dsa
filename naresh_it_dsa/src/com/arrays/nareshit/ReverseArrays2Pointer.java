package com.arrays.nareshit;

import java.util.Arrays;

public class ReverseArrays2Pointer {
	
	public static void main(String[] args) {
		int [] a = new int[]{4, 5, 7, 8, 2};
		int i = 0;
		int j = a.length-1;
		int t = 0;
		System.out.println(Arrays.toString(a));
		while (i < j) {
			t = a[i];
			a[i] = a[j];
			a[j] = t;
			i++;
			j--;
		}
		System.out.println(Arrays.toString(a));
	}
}
