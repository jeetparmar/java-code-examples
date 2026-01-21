package com.example.java8.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

//Map – Count frequency of elements
public class MapFrequency {

	public static void main(String[] args) {
		List<String> items = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");

		Map<String, Long> frequency = items.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()));

		System.out.println(frequency);
		// {orange=1, banana=2, apple=3}
	}
}
