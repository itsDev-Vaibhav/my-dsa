package com.arrays.nareshit;

public class ReverseArraysAPP1 {

	public static void main(String[] args) {
		int [] a = new int[]{4, 5, 7, 8, 2};
		int [] b = new int[a.length];
		int n = a.length;
		
		System.out.println("Orignal Arrays: ");
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
		
		
		for (int i = 0; i < n; i++) {
			b[i] = a[n - i -1];
		}
		
		System.out.println("Temp Arrays: ");
		for (int i = 0; i < b.length; i++) {
			System.out.print(b[i] + " ");
		}

	}

}
