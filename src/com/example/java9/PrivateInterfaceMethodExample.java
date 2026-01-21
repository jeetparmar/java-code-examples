package com.example.java9;

interface Logger {

	default void logInfo(String msg) {
		log("INFO", msg);
	}

	default void logError(String msg) {
		log("ERROR", msg);
	}

	private void log(String level, String msg) {
		System.out.println(level + ": " + msg);
	}
}

public class PrivateInterfaceMethodExample {
	public static void main(String[] args) {

		Logger logger = new Logger() {
		};
		logger.logInfo("Application started");
		logger.logError("Something went wrong");
	}
}
