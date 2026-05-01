package com.basic;

//sum of factors of given number

public class Demo2 {

	public static void main(String[] args) {

		int a = 10;
		int sum = 0;

		for (int i = 1; i <= 10; i++) {

			if (a % i == 0) {

				System.out.println(i);
				sum = sum + i;
			}

		}

		System.out.println(sum);
	}

}
