package com.example.java11;

import java.util.Optional;

public class OptionalIsEmptyExample {

	public static void main(String[] args) {
		Optional<String> opt = Optional.empty();
		System.out.println(opt.isEmpty()); // true
	}
}
