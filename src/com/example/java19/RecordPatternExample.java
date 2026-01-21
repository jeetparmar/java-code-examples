package com.example.java19;

record Point(int x, int y) {
}

public class RecordPatternExample {

	public static void main(String[] args) {
		Object obj = new Point(5, 10);
		if (obj instanceof Point(int x, int y)) {
			System.out.println("X: " + x + ", Y: " + y);
		}
	}
}
