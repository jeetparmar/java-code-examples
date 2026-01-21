package com.example.java9.stream;

import java.util.stream.Stream;

public class StreamOfNullableExample {

	public static void main(String[] args) {
		String value = null;
		Stream.ofNullable(value).forEach(System.out::println); // no output, no NPE
	}
}
