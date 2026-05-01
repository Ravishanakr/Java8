package com.basic;

//perfect number program

/*
6 is perfect number because 1+2+3(coefficients sum) =6
28..
*/
public class Demo3 {

	public static void main(String[] args) {

		int a = 6;
		int sum=0;

		for (int i = 1; i < a; i++) {

			if (a % i == 0) {

				System.out.println(i);
				sum=sum+i;
			}

		}

		
		
		if(sum==a)
		{
			System.out.println(sum+" Perfect number");
		}
	}

}
