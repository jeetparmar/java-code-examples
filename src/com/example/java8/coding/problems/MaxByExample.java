package com.example.java8.coding.problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//List – Find max element by custom criteria
public class MaxByExample {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "kiwi", "strawberry");

		String longest = words.stream().max(Comparator.comparingInt(String::length)).orElse("");

		System.out.println("Longest word: " + longest); // strawberry
	}
}
