package com.demo;

public class Demo2 {

	public static void main(String[] args) {

		try {
			String s = null;
			int i = s.length();

		} catch (NullPointerException e) {
			e.printStackTrace();
			System.out.println("NullPointerException executed");
			System.out.println();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println();
			System.out.println("NullPointerException executed");

		}
		System.out.println("All lines executed");
	}

}
