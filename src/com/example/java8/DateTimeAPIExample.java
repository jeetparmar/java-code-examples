package com.example.java8;

import java.time.LocalDate;
import java.time.Period;

public class DateTimeAPIExample {
	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		LocalDate birthDate = LocalDate.of(1986, 05, 16);

		Period age = Period.between(birthDate, today);

		System.out.println("Age: " + age.getYears());

	}
}
