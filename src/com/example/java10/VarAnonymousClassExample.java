package com.example.java10;

public class VarAnonymousClassExample {

	public static void main(String[] args) {
		var runnable = new Runnable() {
			@Override
			public void run() {
				System.out.println("Anonymous class");
			}
		};
		runnable.run();
	}
}
