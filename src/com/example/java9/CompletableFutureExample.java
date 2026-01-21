package com.example.java9;

import java.util.concurrent.*;

public class CompletableFutureExample {

	public static void main(String[] args) {

		CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello").completeOnTimeout("Timeout", 1,
				TimeUnit.SECONDS);

		System.out.println(future.join());
	}
}
