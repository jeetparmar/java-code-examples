package com.example.java21;

public class VirtualThreadExample {

	public static void main(String[] args) throws InterruptedException {
		// Single virtual thread
		Thread vt = Thread.startVirtualThread(() -> {
			System.out.println("Running in virtual thread: " + Thread.currentThread());
		});
		vt.join();

		// Thousands of virtual threads
		for (int i = 0; i < 5_000; i++) {
			Thread.startVirtualThread(() -> {
				// lightweight concurrent task
			});
		}
		System.out.println("Virtual threads completed!");
	}
}
