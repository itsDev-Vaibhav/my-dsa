package com.arrays.nareshit;

import java.util.Scanner;

public class ReadingArrays {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n = scanner.nextInt();
		//Reading elements
		int[] a = new int[n];
		for (int i = 0; i < n; i++) {
			a[i] = scanner.nextInt();
		}
		
		//Display elements
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] +" ");
		}
		scanner.close();
	}

}
