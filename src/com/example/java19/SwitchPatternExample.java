package com.example.java19;

sealed interface Shape permits Circle, Rectangle {
}

final class Circle implements Shape {
	double r = 2;
}

final class Rectangle implements Shape {
	double w = 3, h = 4;
}

public class SwitchPatternExample {

	public static void main(String[] args) {
		Shape shape = new Rectangle();
		double area = switch (shape) {
		case Circle c -> Math.PI * c.r * c.r;
		case Rectangle r -> r.w * r.h;
		};
		System.out.println("Area: " + area);
	}
}
