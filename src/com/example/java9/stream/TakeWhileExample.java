package com.example.java9.stream;

import java.util.stream.Stream;

public class TakeWhileExample {

	public static void main(String[] args) {
		Stream.of(2, 4, 6, 7, 8, 10).takeWhile(n -> n % 2 == 0).forEach(System.out::println);
	}
}
