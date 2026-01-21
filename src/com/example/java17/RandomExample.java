package com.example.java17;

import java.util.random.*;

public class RandomExample {

	public static void main(String[] args) {
		RandomGenerator generator = RandomGenerator.of("L64X128MixRandom");
		for (int i = 0; i < 5; i++) {
			System.out.println(generator.nextInt(100));
		}
	}
}
