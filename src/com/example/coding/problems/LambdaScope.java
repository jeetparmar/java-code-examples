package com.example.coding.problems;

import java.util.Arrays;
import java.util.List;

public class LambdaScope {

	public static void main(String[] args) {
		int factor = 2;
		List<Integer> nums = Arrays.asList(1, 2, 3);
		nums.forEach(n -> System.out.println(n * factor));
	}
}
