package com.basic2;

//Program for Armstrong Numbers
public class Demo1 {

	public static void main(String[] args) {

		for (int i = 1; i < 1000; i++) {
			extracted(i);
		}
	}

	private static void extracted(Integer num) {
		int number = num;

		int temp = number;
		int digits = 0;
		int res = 0;

		while (temp > 0) {
			temp = temp / 10;
			digits++;
		}

		// System.out.println(digits);

		while (number > 0) {

			int x = number % 10;

			res = (int) (res + Math.pow(x, digits));

			number = number / 10;

		}
		if (num == res) {
			System.out.println(res + " is an Arm Strong Number");
		}
	}

}
