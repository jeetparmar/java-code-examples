package com.example.java14.switchex;

public class SwitchNullExample {

	public static void main(String[] args) {
		String role = null;

		String access = switch (role) {
		case "ADMIN" -> "FULL";
		case "USER" -> "LIMITED";
		case null -> "NO ACCESS";
		default -> "UNKNOWN";
		};

		System.out.println(access);
	}
}
