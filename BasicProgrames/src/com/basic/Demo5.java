package com.basic;

//Prime of given number
//having only 2 factors(divisible by one and number itself)
public class Demo5 {

	public static void main(String[] args) {

		int a = 10;
		int count = 0;

		for (int i = 1; i <= a; i++) {

			
			if(a%i==0)
			{
				count++;
			}
			
			
		}

		if(count==2)
		{
			System.out.println(a +" Prime number");
		}
	}

}
