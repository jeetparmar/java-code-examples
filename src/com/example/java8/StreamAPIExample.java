package com.example.java8;

import java.util.List;
import java.util.stream.Collectors;

class Employee {
	String name;
	int age;
	double salary;

	Employee(String name, int age, double salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
	}
}

public class StreamAPIExample {
	public static void main(String[] args) {

		List<Employee> employees = List.of(new Employee("Amit", 30, 50000), new Employee("Jeet", 35, 80000),
				new Employee("Ravi", 25, 40000));

		List<String> names = employees.stream().filter(e -> e.age > 30).map(e -> e.name).collect(Collectors.toList());

		System.out.println(names);
	}
}
