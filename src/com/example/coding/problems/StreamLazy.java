package com.example.coding.problems;

import java.util.stream.Stream;

public class StreamLazy {

	public static void main(String[] args) {
		Stream<Integer> s = Stream.of(1, 2, 3, 4).filter(n -> {
			System.out.println("Filtering " + n);
			return n % 2 == 0;
		});
		System.out.println("Stream created");
		s.forEach(System.out::println);
	}
}
