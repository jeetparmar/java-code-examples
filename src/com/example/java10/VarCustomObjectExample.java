package com.example.java10;

class User {
	String name;
	int age;

	User(String name, int age) {
		this.name = name;
		this.age = age;
	}
}

public class VarCustomObjectExample {

	public static void main(String[] args) {
		var user = new User("Jeet", 34);
		System.out.println(user.name);
		System.out.println(user.age);
	}
}
