package com.example.java8;

import java.lang.annotation.*;

@Repeatable(Hints.class)
@interface Hint {
	String value();
}

@Retention(RetentionPolicy.RUNTIME)
@interface Hints {
	Hint[] value();
}

@Hint("hint1")
@Hint("hint2")
public class RepeatableAnnotationExample {

	public static void main(String[] args) {
		Hint[] hints = RepeatableAnnotationExample.class.getAnnotationsByType(Hint.class);
		for (Hint h : hints)
			System.out.println(h.value());
	}
}
