package com.example.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

public class StreamCollectorTricky {

	public static void main(String[] args) {
		List<String> items = List.of("apple", "banana", "apple");
		Map<String, Integer> countMap = items.stream().collect(Collectors.toMap(s -> s, s -> 1));
//		Fixed
//		Map<String, Integer> countMap = items.stream().collect(Collectors.toMap(s -> s, s -> 1, Integer::sum));
		System.out.println(countMap);
	}
}
