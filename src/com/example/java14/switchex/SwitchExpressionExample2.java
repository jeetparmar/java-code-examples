package com.example.java14.switchex;

public class SwitchExpressionExample2 {

	public static void main(String[] args) {
		int day = 6;

		String type = switch (day) {
		case 1, 2, 3, 4, 5 -> "Weekday";
		case 6, 7 -> "Weekend";
		default -> throw new IllegalArgumentException("Invalid day");
		};

		System.out.println(type);
	}
}
