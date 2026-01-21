package com.example.java8;

import java.util.stream.*;

public class LambdaCaptureExample {

	public static void main(String[] args) {

		int factor = 3;
		int[] numbers = { 1, 2, 3 };

		int[] result = IntStream.of(numbers).map(n -> n * factor) // captures effectively final variable
				.toArray();

		for (int r : result)
			System.out.println(r);
	}
}
