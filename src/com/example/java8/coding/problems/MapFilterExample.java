package com.example.java8.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

//Map – Filter entries
public class MapFilterExample {
	public static void main(String[] args) {
		Map<String, Integer> map = Map.of("Alice", 30, "Bob", 25, "Charlie", 35);

		Map<String, Integer> filtered = map.entrySet().stream().filter(entry -> entry.getValue() > 30)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		System.out.println(filtered); // {Charlie=35}
	}
}