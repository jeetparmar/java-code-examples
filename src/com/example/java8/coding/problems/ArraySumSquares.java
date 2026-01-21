package com.example.java8.coding.problems;

import java.util.Arrays;

//Array – Sum of squares of even numbers
public class ArraySumSquares {

	public static void main(String[] args) {
		int[] numbers = { 1, 2, 3, 4, 5, 6 };

		int sum = Arrays.stream(numbers) // convert to IntStream
				.filter(n -> n % 2 == 0) // keep even numbers
				.map(n -> n * n) // square each
				.sum(); // sum

		System.out.println("Sum of squares of even numbers: " + sum); // 2^2 + 4^2 + 6^2 = 56
	}
}
