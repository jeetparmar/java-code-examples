package com.example.java11;

import java.nio.file.*;

public class FilesReadWriteExample {

	public static void main(String[] args) throws Exception {
		Path path = Path.of("sample.txt");
		Files.writeString(path, "Hello Java 11");
		String content = Files.readString(path);
		System.out.println(content);
	}
}
