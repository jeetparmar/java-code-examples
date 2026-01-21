package com.example.java14.switchex;

public class SwitchYieldExample {

	public static void main(String[] args) {
		int marks = 85;

		String grade = switch (marks) {
		case 90, 100 -> "A+";
		case 80, 89 -> {
			System.out.println("Good score");
			yield "A";
		}
		case 70, 79 -> "B";
		default -> "Fail";
		};

		System.out.println("Grade: " + grade);
	}
}
