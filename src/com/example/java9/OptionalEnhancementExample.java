package com.example.java9;

import java.util.Optional;

public class OptionalEnhancementExample {

	public static void main(String[] args) {
		Optional<String> optional = Optional.empty();
		optional.ifPresentOrElse(System.out::println, () -> System.out.println("Value not present"));
	}
}
