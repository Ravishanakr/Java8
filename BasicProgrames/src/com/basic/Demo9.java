package com.basic;

//program to check Palindrome or not
public class Demo9 {

	public static void main(String[] args) {

		int num = 1121;
		int temp = num;
		int palin = 0;

		while (num > 0) {
			int rem = num % 10;
			palin = palin * 10 + rem;

			num = num / 10;

		}

		if (temp == palin) {
			System.out.println("Palindrom");
		}
	}

}
