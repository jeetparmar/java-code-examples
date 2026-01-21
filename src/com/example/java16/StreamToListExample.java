package com.example.java16;

import java.util.List;

public class StreamToListExample {

	public static void main(String[] args) {
		List<String> list = List.of("Java", "Spring", "Docker");
		List<String> result = list.stream().filter(s -> s.startsWith("J")).toList();
		System.out.println(result);
	}
}
