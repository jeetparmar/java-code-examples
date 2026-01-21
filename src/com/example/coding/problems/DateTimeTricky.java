package com.example.coding.problems;

import java.time.*;

public class DateTimeTricky {
	public static void main(String[] args) {
		LocalDate date = LocalDate.of(2023, 1, 31);
		System.out.println(date.plusMonths(1));
	}
}
