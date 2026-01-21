package com.example.java8;

import java.util.function.*;

public class FunctionCompositionExample {

	public static void main(String[] args) {

		Function<Integer, Integer> multiplyBy2 = x -> x * 2;
		Function<Integer, Integer> add10 = x -> x + 10;

		// Compose: add10(multiplyBy2(x))
		Function<Integer, Integer> combined = multiplyBy2.andThen(add10);

		System.out.println(combined.apply(5)); // (5*2)+10 = 20
	}
}
