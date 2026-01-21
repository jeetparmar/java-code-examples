package com.example.java9;

import java.util.List;

public class ImmutableCollectionExample {

	public static void main(String[] args) {

		List<String> roles = List.of("ADMIN", "USER");
		System.out.println(roles);
	}
}
