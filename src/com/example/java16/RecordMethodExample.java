package com.example.java16;

record Employee(String name, double salary) {
	public double annualSalary() {
		return salary * 12;
	}
}

public class RecordMethodExample {

	public static void main(String[] args) {
		Employee emp = new Employee("Amit", 80000);
		System.out.println(emp.annualSalary());
	}
}
