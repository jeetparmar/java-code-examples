package com.example.java21;

import java.util.concurrent.Executors;

public class VirtualThreadExecutorExample {

	public static void main(String[] args) {

		try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
			executor.submit(() -> {
				System.out.println("Processing task in virtual thread");
			});
		}
	}
}
