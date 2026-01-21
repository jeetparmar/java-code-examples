package com.example.java8;

import java.util.stream.IntStream;

public class ParallelStreamExample {

	public static void main(String[] args) {
		int sum = IntStream.rangeClosed(1, 1_000_000).parallel() // Parallel execution
				.sum();
		System.out.println("Sum: " + sum);
	}
}
