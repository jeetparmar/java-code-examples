package com.example.java8;

@FunctionalInterface
interface Calculator {
	int calculate(int a, int b);
}

public class FunctionalInterfaceExample {
	public static void main(String[] args) {
		Calculator add = (a, b) -> a + b;
		System.out.println(add.calculate(2, 3));

		Calculator multiply = (a, b) -> a * b;
		System.out.println(multiply.calculate(2, 3));
	}
}
