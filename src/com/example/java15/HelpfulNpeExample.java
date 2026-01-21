package com.example.java15;

public class HelpfulNpeExample {

	public static void main(String[] args) {
		Person person = new Person();
		System.out.println(person.address.city);
	}
}

class Person {
	Address address;
}

class Address {
	String city;
}
