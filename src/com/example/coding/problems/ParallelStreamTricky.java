package com.example.coding.problems;

import java.util.*;
import java.util.stream.IntStream;

public class ParallelStreamTricky {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		IntStream.range(0, 1000).parallel().forEach(list::add); // <-- Unsafe!
		System.out.println(list.size()); // Could be < 1000
		
//		ArrayList is not thread-safe
//		Fix: use Collections.synchronizedList() or Collectors.toList()
	}
}
