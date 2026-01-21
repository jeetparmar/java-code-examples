package com.example.java18;

import java.nio.file.Files;
import java.nio.file.Path;

public class Utf8Example {
	public static void main(String[] args) throws Exception {

		Path file = Path.of("example.txt");

		// Writes UTF-8 by default (Java 18+)
		Files.writeString(file, "Hello Java 18 – UTF-8");
		String content = Files.readString(file);

		System.out.println(content);
	}
}
