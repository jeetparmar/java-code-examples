package com.example.java8;

import java.util.List;

public class MethodReferenceExample {
	
	public static void main(String[] args) {

		List<String> names = List.of("Java", "Python", "Go");

		names.forEach(System.out::println);
	}
}
