package com.example.java8.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

//List – Grouping by first character
public class ListGroupByExample {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "apricot", "blueberry", "cherry");

		Map<Character, List<String>> grouped = words.stream().collect(Collectors.groupingBy(word -> word.charAt(0)));

		System.out.println(grouped);
		// {a=[apple, apricot], b=[banana, blueberry], c=[cherry]}
	}
}
