package com.basic;

//perfect numbers from 1 to 1000

public class Demo4 {

	public static void main(String[] args) {

		// int a = 6;

		for (int i = 1; i < 1000; i++) {

			int sum = 0;

			for (int j = 1; j < i; j++) {

				if (i % j == 0) {

					sum = sum + j;
				}

			}

			if (sum == i) {
				System.out.println(sum);

			}
		}

	}

}
