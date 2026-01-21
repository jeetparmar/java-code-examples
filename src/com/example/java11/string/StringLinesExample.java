package com.example.java11.string;

public class StringLinesExample {

	public static void main(String[] args) {
		String text = "Java\nSpring\nDocker";
		text.lines().forEach(System.out::println);
	}
}
