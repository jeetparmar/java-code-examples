package com.example.java18;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class LambdaServerExample {

	public static void main(String[] args) throws Exception {
		HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);
		server.createContext("/greet", exchange -> {
			String response = "Greetings from Java 18!";
			exchange.sendResponseHeaders(200, response.getBytes().length);
			exchange.getResponseBody().write(response.getBytes());
			exchange.close();
		});
		server.start();
		System.out.println("Server running at http://localhost:8081/greet");
	}
}
