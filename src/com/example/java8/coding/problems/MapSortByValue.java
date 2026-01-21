package com.example.java8.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

//Map – Sort by value
public class MapSortByValue {
	public static void main(String[] args) {
		Map<String, Integer> map = new HashMap<>();
		map.put("Alice", 30);
		map.put("Bob", 25);
		map.put("Charlie", 35);

		Map<String, Integer> sorted = map.entrySet().stream().sorted(Map.Entry.comparingByValue()) // sort by value
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

		System.out.println(sorted);
		// {Bob=25, Alice=30, Charlie=35}
	}
}