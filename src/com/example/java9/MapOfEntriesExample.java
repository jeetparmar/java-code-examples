package com.example.java9;

import java.util.*;

public class MapOfEntriesExample {
	public static void main(String[] args) {

		Map<String, String> countries = Map.ofEntries(Map.entry("IN", "India"), Map.entry("US", "United States"),
				Map.entry("UK", "United Kingdom"));

		System.out.println(countries);
	}
}
