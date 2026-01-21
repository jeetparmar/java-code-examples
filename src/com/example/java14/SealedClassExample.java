package com.example.java14;

sealed interface Shape permits Circle, Square {
}

final class Circle implements Shape {
}

final class Square implements Shape {
}

public class SealedClassExample {
	public static void main(String[] args) {
		Shape shape = new Circle();
		System.out.println(shape.getClass().getSimpleName());
	}
}
