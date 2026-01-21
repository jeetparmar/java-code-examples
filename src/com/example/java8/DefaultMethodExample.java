package com.example.java8;

interface Vehicle {
	default void start() {
		System.out.println("Vehicle started");
	}
}

public class DefaultMethodExample implements Vehicle {

	public static void main(String[] args) {
		new DefaultMethodExample().start();
	}
}
