package com.example.java14.switchex;

public class SwitchMultiLabelExample {

	public static void main(String[] args) {
		String httpMethod = "POST";

		boolean hasBody = switch (httpMethod) {
		case "POST", "PUT", "PATCH" -> true;
		case "GET", "DELETE" -> false;
		default -> throw new IllegalStateException("Invalid method");
		};

		System.out.println(hasBody);
	}
}
