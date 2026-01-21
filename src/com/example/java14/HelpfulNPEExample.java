package com.example.java14;

public class HelpfulNPEExample {

	public static void main(String[] args) {
		User user = null;
		System.out.println(user.getProfile().getEmail());
	}
}

class User {
	Profile profile;

	Profile getProfile() {
		return profile;
	}
}

class Profile {
	String email;

	String getEmail() {
		return email;
	}
}
