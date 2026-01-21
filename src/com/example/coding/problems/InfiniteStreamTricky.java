package com.example.coding.problems;

import java.util.stream.Stream;

public class InfiniteStreamTricky {
	public static void main(String[] args) {
		Stream<Integer> infinite = Stream.iterate(0, n -> n + 1);
//		infinite.forEach(System.out::println); // ⚠️ Runs forever
		infinite.limit(5).forEach(System.out::println); // Safe
	}
}
