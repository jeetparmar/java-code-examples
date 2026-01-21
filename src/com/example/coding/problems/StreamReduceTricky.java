package com.example.coding.problems;

import java.util.Arrays;

public class StreamReduceTricky {

	public static void main(String[] args) {
		int[] numbers = { 1, 2, 3, 4, 5 };
		int sum = Arrays.stream(numbers).filter(n -> n % 2 == 0).reduce(0, (a, b) -> a * b); // <-- Bug
//		int sum = Arrays.stream(numbers).filter(n -> n % 2 == 0).reduce(0, (a, b) -> a + b); // <-- Fix
		System.out.println(sum);
	}
}
