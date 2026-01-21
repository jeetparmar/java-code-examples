package com.example.java10;

import java.util.List;

public class VarLoopExample {

	public static void main(String[] args) {
		var numbers = List.of(10, 20, 30);
		for (var n : numbers) {
			System.out.println(n);
		}
	}
}
