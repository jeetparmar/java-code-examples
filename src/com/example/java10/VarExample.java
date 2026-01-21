package com.example.java10;

import java.util.List;
import java.util.Map;

public class VarExample {

	public static void main(String[] args) {

		var message = "Hello Java 10";
		var numbers = List.of(1, 2, 3);
		var names = List.of("Java", "Python", "Go");
		var map = Map.of("A", 1, "B", 2);

		System.out.println(message);
		System.out.println(numbers);
		System.out.println(names);
		System.out.println(map);
	}
}
