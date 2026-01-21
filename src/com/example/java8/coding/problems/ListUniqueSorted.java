package com.example.java8.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

//List – Remove duplicates and sort
public class ListUniqueSorted {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Alice", "Bob", "Alice", "Charlie", "Bob");

		List<String> uniqueSorted = names.stream().distinct() // remove duplicates
				.sorted() // natural order
				.collect(Collectors.toList());

		System.out.println(uniqueSorted); // [Alice, Bob, Charlie]
	}
}
