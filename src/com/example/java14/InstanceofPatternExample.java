package com.example.java14;

public class InstanceofPatternExample {

	public static void main(String[] args) {
		Object obj = "Hello Java";

		if (obj instanceof String s) {
			System.out.println(s.toUpperCase());
		}
	}
}
