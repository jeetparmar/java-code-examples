package com.example.java11.string;

public class StringStripExample {

	public static void main(String[] args) {
		String s = "  Hello Java  ";
		System.out.println(s.strip());
		System.out.println(s.stripLeading());
		System.out.println(s.stripTrailing());
	}
}
