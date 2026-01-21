package com.example.java16;

import java.util.stream.Stream;

public class MapMultiExample {

	public static void main(String[] args) {
		Stream.of("a,b", "c,d").mapMulti((value, consumer) -> {
			for (String s : value.split(",")) {
				consumer.accept(s);
			}
		}).forEach(System.out::println);
	}
}
