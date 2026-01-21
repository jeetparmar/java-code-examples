package com.example.java10;

import java.util.List;

public class VarStreamExample {

	public static void main(String[] args) {
		var names = List.of("Java", "Spring", "Docker");
		var filtered = names.stream().filter(s -> s.startsWith("S")).toList();
		System.out.println(filtered);
	}
}
