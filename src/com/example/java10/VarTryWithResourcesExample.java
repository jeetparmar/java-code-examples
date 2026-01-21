package com.example.java10;

import java.io.*;

public class VarTryWithResourcesExample {

	public static void main(String[] args) throws Exception {
		var reader = new BufferedReader(new FileReader("test.txt"));
		try (reader) {
			System.out.println(reader.readLine());
		}
	}
}
