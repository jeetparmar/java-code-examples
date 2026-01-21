package com.example.java8;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsExample {

	public static void main(String[] args) {
		List<String> fruits = Arrays.asList("Apple", "Banana", "Apple", "Orange");
		Map<String, Long> countMap = fruits.stream().collect(Collectors.groupingBy(f -> f, Collectors.counting()));
		System.out.println(countMap); // {Apple=2, Banana=1, Orange=1}
	}
}
