package com.strings.nareshit;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class A1_Reverse_Strings {

	public static void main(String[] args) {
		A1_Reverse_Strings ar = new A1_Reverse_Strings();
		String input = "    the sky    is blue ";
		System.out.println(input);
		System.out.println( ar.solveString(input));

	}

	private String solveString(String input) {
		List<String> asList = Arrays.asList(input.trim().split("\\s+"));
		Collections.reverse(asList);
		return String.join(" ", asList);
	}

}
