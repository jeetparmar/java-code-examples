package com.example.java8;

import java.util.Arrays;
import java.util.List;

public class LambdaExample {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Java", "Python", "Go");
		// Lambda expression
		names.forEach(name -> System.out.println(name));
	}
}
