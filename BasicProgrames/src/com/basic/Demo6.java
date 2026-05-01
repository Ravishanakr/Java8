package com.basic;

//program to display digits of given number
public class Demo6 {

	public static void main(String[] args) {

		int a = 778;

		while (a > 0) {

			// gives the last digit of the number
			int b = a % 10;
			
			System.out.print(b);
			
			// removes the last digit of the number
			a = a / 10;
		}

	}

}
