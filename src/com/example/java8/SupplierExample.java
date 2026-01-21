package com.example.java8;

import java.util.function.*;

public class SupplierExample {

	public static void main(String[] args) {
		Supplier<Double> randomSupplier = () -> {
			System.out.println("Generating random value...");
			return Math.random();
		};
		System.out.println("Before calling get()");
		System.out.println(randomSupplier.get()); // Lazy: only evaluated here
		System.out.println(randomSupplier.get());
	}
}
