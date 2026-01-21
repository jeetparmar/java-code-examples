package com.example.java19;

public class VirtualThreadExample {

	public static void main(String[] args) throws Exception {
		// Start a virtual thread
		Thread vt = Thread.startVirtualThread(() -> {
			System.out.println("Running in virtual thread: " + Thread.currentThread());
		});

		vt.join(); // Wait for completion

		// Create multiple virtual threads
		for (int i = 0; i < 5; i++) {
			Thread.startVirtualThread(() -> System.out.println("Task executed in " + Thread.currentThread()));
		}
	}
}
