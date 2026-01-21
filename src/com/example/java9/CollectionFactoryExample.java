package com.example.java9;

import java.util.*;

public class CollectionFactoryExample {

	public static void main(String[] args) {

		List<String> list = List.of("A", "B", "C");
		Set<Integer> set = Set.of(1, 2, 3);
		Map<String, Integer> map = Map.of("One", 1, "Two", 2, "Three", 3);

		System.out.println(list);
		System.out.println(set);
		System.out.println(map);

		// list.add("D"); // UnsupportedOperationException
	}
}
