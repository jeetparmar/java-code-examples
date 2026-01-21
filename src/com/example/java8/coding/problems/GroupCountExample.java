package com.example.java8.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

//List – Group and count
public class GroupCountExample {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("a", "b", "a", "c", "b", "a");

		Map<String, Long> groupedCount = list.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()));

		System.out.println(groupedCount); // {a=3, b=2, c=1}
	}
}
