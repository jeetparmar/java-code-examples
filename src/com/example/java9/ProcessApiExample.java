package com.example.java9;

public class ProcessApiExample {

	public static void main(String[] args) {
		ProcessHandle.allProcesses().limit(5)
				.forEach(p -> System.out.println(p.pid() + " " + p.info().command().orElse("Unknown")));
	}
}
