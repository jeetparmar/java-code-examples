package com.example.java8;

import java.util.function.*;

public class HigherOrderLambdaExample {

	public static void main(String[] args) {
		Function<Integer, Function<Integer, Integer>> adder = x -> (y -> x + y);

		Function<Integer, Integer> add5 = adder.apply(5);
		System.out.println(add5.apply(10)); // 15
	}
}
