package com.example.java8;

import java.util.Optional;

public class OptionalLambdaExample {

	public static void main(String[] args) {
		Optional<String> name = Optional.of("Jeet");

		// Lambda inside Optional
		name.map(String::toUpperCase).ifPresent(n -> System.out.println("Hello " + n));
	}
}
