package com.example.java9.stream;

import java.util.stream.Stream;

public class DropWhileExample {

	public static void main(String[] args) {
		Stream.of(2, 4, 6, 7, 8, 10).dropWhile(n -> n % 2 == 0).forEach(System.out::println);
	}
}
