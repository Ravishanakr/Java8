package com.demo;

public class Demo1 {

	public static void main(String[] args) {

		try {
			int i = 10 / 0;

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println();
		}
		System.out.println("All lines executed");
	}

}
