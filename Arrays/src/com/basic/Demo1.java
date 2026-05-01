package com.basic;

import java.util.Arrays;

public class Demo1 {

	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 1, 2, 3 };

		Arrays.sort(a);
		int k = 0;

		int[] res = new int[a.length];

		for (int i = 0; i < a.length-1; i++) {

			if (a[i] != a[i + 1]) {

				res[k++] = a[i];
			}

		}
		res[k++] = a[a.length - 1];


		for (int i = 0; i < res.length; i++) {

			System.out.println(res[i]);
		}

	}

}
