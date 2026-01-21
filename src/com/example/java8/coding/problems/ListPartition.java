package com.example.java8.coding.problems;

import java.util.*;
import java.util.stream.Collectors;

//List – Partitioning even and odd numbers
public class ListPartition {

	public static void main(String[] args) {
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);

		Map<Boolean, List<Integer>> partitioned = nums.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

		System.out.println(partitioned);
		// {false=[1, 3, 5], true=[2, 4, 6]}
	}
}
