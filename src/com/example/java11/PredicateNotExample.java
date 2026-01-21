package com.example.java11;

import java.util.List;
import java.util.function.Predicate;

public class PredicateNotExample {

	public static void main(String[] args) {
		List<String> values = List.of("Java", "", "Spring", "");
		values.stream().filter(Predicate.not(String::isBlank)).forEach(System.out::println);
	}
}
