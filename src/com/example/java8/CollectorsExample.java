package com.example.java8;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsExample {

	public static void main(String[] args) {
		toListExample();
		toSetExample();
		toMapExample();
		reducingExample();
		joiningExample();
		mappingExample();
		groupingByExample();
		groupingByMappingExample();
		groupingByCountingExample();
		partitioningByExample();
		collectingAndThenExample();
		summarizingIntExample();
	}

	private static void toListExample() {
		List<Integer> list = Arrays.asList(1, 2, 3, 4);
		List<Integer> result = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
		System.out.println(result); // [2, 4]
	}

	private static void toSetExample() {
		List<Integer> list = Arrays.asList(1, 2, 2, 3, 3, 4);
		Set<Integer> result = list.stream().collect(Collectors.toSet());
		System.out.println(result); // [1, 2, 3, 4]
	}

	private static void toMapExample() {
		List<String> list = Arrays.asList("apple", "banana", "apple");
		Map<String, Integer> map = list.stream().collect(Collectors.toMap(s -> s, s -> 1, Integer::sum));
		System.out.println(map); // {apple=2, banana=1}
	}

	private static void reducingExample() {
		List<Integer> nums = Arrays.asList(1, 2, 3, 4);
		int sum = nums.stream().collect(Collectors.reducing(0, Integer::sum));
		System.out.println(sum); // 10
	}

	private static void joiningExample() {
		List<String> words = Arrays.asList("Java", "is", "awesome");
		String result = words.stream().collect(Collectors.joining(" "));
		System.out.println(result); // Java is awesome
	}

	private static void mappingExample() {
		List<String> names = Arrays.asList("Alice", "Bob");
		List<Integer> lengths = names.stream().collect(Collectors.mapping(String::length, Collectors.toList()));
		System.out.println(lengths); // [5, 3]
	}

	private static void groupingByExample() {
		List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Anna");
		Map<Character, List<String>> grouped = names.stream().collect(Collectors.groupingBy(name -> name.charAt(0)));
		System.out.println(grouped); // {A=[Alice, Anna], B=[Bob], C=[Charlie]}
	}

	private static void groupingByMappingExample() {
		List<String> names = Arrays.asList("Alice", "Bob");
		Map<Character, List<Integer>> result = names.stream().collect(
				Collectors.groupingBy(name -> name.charAt(0), Collectors.mapping(String::length, Collectors.toList())));
		System.out.println(result);
		// {A=[5], B=[3]}

	}

	private static void groupingByCountingExample() {
		List<String> fruits = Arrays.asList("Apple", "Banana", "Apple", "Orange");
		Map<String, Long> countMap = fruits.stream().collect(Collectors.groupingBy(f -> f, Collectors.counting()));
		System.out.println(countMap); // {Apple=2, Banana=1, Orange=1}
	}

	private static void partitioningByExample() {
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
		Map<Boolean, List<Integer>> result = nums.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
		System.out.println(result); // {true=[2,4,6], false=[1,3,5]}
	}

	private static void collectingAndThenExample() {
		List<String> list = Arrays.asList("a", "b", "c");
		List<String> unmodifiable = list.stream()
				.collect(Collectors.collectingAndThen(Collectors.toList(), Collections::unmodifiableList));
		System.out.println(unmodifiable);
	}

	private static void summarizingIntExample() {
		List<Integer> nums = Arrays.asList(10, 20, 30);
		IntSummaryStatistics stats = nums.stream().collect(Collectors.summarizingInt(Integer::intValue));
		System.out.println(stats.getSum()); // 60
		System.out.println(stats.getAverage()); // 20
		System.out.println(stats.getMax()); // 30
	}

}
