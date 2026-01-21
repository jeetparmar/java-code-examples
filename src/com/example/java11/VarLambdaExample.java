package com.example.java11;

import java.util.List;

public class VarLambdaExample {

	public static void main(String[] args) {
		List<String> names = List.of("Java", "Spring", "Docker");
		names.stream().map((var s) -> s.toUpperCase()).forEach(System.out::println);
	}
}
