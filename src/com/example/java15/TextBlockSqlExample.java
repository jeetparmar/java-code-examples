package com.example.java15;

public class TextBlockSqlExample {

	public static void main(String[] args) {
		String sql = """
				SELECT id, name, role
				FROM users
				WHERE active = true
				ORDER BY name
				""";
		System.out.println(sql);
	}
}
