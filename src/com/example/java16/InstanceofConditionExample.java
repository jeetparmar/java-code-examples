package com.example.java16;

public class InstanceofConditionExample {

	public static void main(String[] args) {
		Object obj = "Hello";
		if (obj instanceof String s && s.length() > 3) {
			System.out.println("Long string: " + s);
		}
	}
}
