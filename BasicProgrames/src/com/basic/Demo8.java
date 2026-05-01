package com.basic;

//program to reverse a number
public class Demo8 {

	public static void main(String[] args) {

		int a = 1234;

		int revNum = 0;

		while (a > 0) {

			// gives the last digit of the number
			int rem = a % 10;

			revNum = revNum * 10 + rem;

			// removes the last digit of the number
			a = a / 10;

		}

		System.out.println(revNum);
	}

}
