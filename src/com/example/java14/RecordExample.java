package com.example.java14;

record Person(String name, int age) {
}

public class RecordExample {

	public static void main(String[] args) {
		Person p = new Person("Jeet", 34);

		System.out.println(p.name());
		System.out.println(p.age());
	}
}
