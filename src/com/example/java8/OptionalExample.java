package com.example.java8;

import java.util.Optional;

class User {
	private String email;

	User(String email) {
		this.email = email;
	}

	String getEmail() {
		return email;
	}
}

public class OptionalExample {
	public static void main(String[] args) {

		User user = new User("test@example.com");

		Optional.ofNullable(user).map(User::getEmail).ifPresent(System.out::println);
	}
}
