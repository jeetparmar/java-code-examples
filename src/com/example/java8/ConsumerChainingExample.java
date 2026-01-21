package com.example.java8;

import java.util.function.*;

public class ConsumerChainingExample {
	public static void main(String[] args) {

		Consumer<String> print = s -> System.out.println("Print: " + s);
		Consumer<String> printLength = s -> System.out.println("Length: " + s.length());

		// Chain consumers
		Consumer<String> chained = print.andThen(printLength);
		chained.accept("Lambda");
	}
}
