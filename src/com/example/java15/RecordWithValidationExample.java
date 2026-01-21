package com.example.java15;

record User(String name, int age) {
	User {
		if (age < 0) {
			throw new IllegalArgumentException("Invalid age");
		}
	}
}

public class RecordWithValidationExample {

	public static void main(String[] args) {
		User p = new User("Jeet", 34);

		System.out.println(p.name());
		System.out.println(p.age());
	}
}
