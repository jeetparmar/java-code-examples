package com.example.coding.problems;

interface A {
	default void hello() {
		System.out.println("A");
	}
}

interface B extends A {
	default void hello() {
		System.out.println("B");
	}
}

public class DiamondProblemExample implements B, A {
	public static void main(String[] args) {
		new DiamondProblemExample().hello();
	}
}
