package com.example.java16;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DayPeriodExample {

	public static void main(String[] args) {
		LocalTime time = LocalTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h B");
		System.out.println(time.format(formatter));
	}
}
