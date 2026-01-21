package com.example.java8;

public class LambdaThreadExample {
	public static void main(String[] args) {
		Runnable r = () -> System.out.println("Hello Lambda");
		new Thread(r).start();
	}
}
