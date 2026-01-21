package com.example.java8;

import java.util.function.*;

public class PredicateChainingExample {
	public static void main(String[] args) {

		Predicate<Integer> isEven = x -> x % 2 == 0;
		Predicate<Integer> isGreaterThan10 = x -> x > 10;

		Predicate<Integer> combined = isEven.and(isGreaterThan10);

		System.out.println(combined.test(12)); // true
		System.out.println(combined.test(8)); // false
	}
}
