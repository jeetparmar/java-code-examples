package com.example.java17;

sealed class Shape permits Circle, Square {
}

final class Circle extends Shape {
}

final class Square extends Shape {
}

public class SealedClassExample {

	public static void main(String[] args) {
		Shape shape = new Circle();
		switch (shape) {
		case Circle c -> System.out.println("Circle selected");
		case Square s -> System.out.println("Square selected");
		default -> throw new IllegalArgumentException("Unexpected value: " + shape);
		}
	}
}
