package com.example.java8;

import java.util.*;
import java.util.stream.*;

public class LambdaMethodRefExample {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

		// Lambda expression
		names.forEach(name -> System.out.println(name));

		// Method reference
		names.forEach(System.out::println);

		// Stream mapping using method reference
		List<String> upper = names.stream().map(String::toUpperCase).collect(Collectors.toList());
		System.out.println(upper);
	}
}
