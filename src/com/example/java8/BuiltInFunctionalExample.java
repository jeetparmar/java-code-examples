package com.example.java8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class BuiltInFunctionalExample {

	public static void main(String[] args) {
		// Function: input -> output
		Function<String, Integer> stringLength = s -> s.length();
		System.out.println(stringLength.apply("Java 8")); // 6

		// Predicate: returns boolean
		Predicate<Integer> isEven = n -> n % 2 == 0;
		System.out.println(isEven.test(4)); // true

		// Consumer: consumes input
		Consumer<String> printer = System.out::println;
		printer.accept("Hello Java 8!");

		// Supplier: provides output
		Supplier<Double> randomValue = () -> Math.random();
		System.out.println(randomValue.get());
	}
}
