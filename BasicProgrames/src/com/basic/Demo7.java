package com.basic;

//Factorial of given number
public class Demo7 {
	public static void main(String[] args) {
		
		int n = 5;
		int fact = 1;

		for (int i = 1; i <= n; i++) {
			fact = fact * i;

		}
		System.out.println(fact + " is thefactorial of " + n);

	}
}
//1*1=1

//1*2=2


//2*3=6

//6*4=24

//24*5=120



