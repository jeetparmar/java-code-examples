package com.example.coding.problems;

import java.util.*;
import java.util.stream.*;

public class StreamFlatMapTricky {

	public static void main(String[] args) {
		List<List<String>> list = List.of(List.of("A", "B"), List.of("C", "D"));

		// Incorrect
		List<Stream<String>> result = list.stream().map(l -> l.stream()).collect(Collectors.toList());
		System.out.println(result);

		// Correct
		List<String> result1 = list.stream().flatMap(List::stream).collect(Collectors.toList());
		System.out.println(result1); // [A, B, C, D]

	}
}
