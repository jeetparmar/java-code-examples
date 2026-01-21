package com.example.coding.problems;

import java.util.Optional;

public class OptionalTricky {

	public static void main(String[] args) {
		User user = null;
		String email = Optional.ofNullable(user).map(User::getEmail).orElse("default@example.com");
		System.out.println(email);
	}
}

class User {
	String email = "user@example.com";

	String getEmail() {
		return email;
	}
}
