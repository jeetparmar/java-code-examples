package com.example.java8.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

//List – Find duplicates
public class ListDuplicates {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("a", "b", "c", "a", "b", "d");

		Set<String> duplicates = list.stream().filter(i -> Collections.frequency(list, i) > 1)
				.collect(Collectors.toSet());

		System.out.println(duplicates); // [a, b]
	}
}
