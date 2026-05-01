package com.demo;

import java.io.IOException;

public class Demo3 {

	public static void main(String[] args) throws IOException {

		try {
			int res = 10 / 0;
		}

		catch (Exception e) {
			e.printStackTrace();
			System.out.println("please execute only when exception occured");
		}

		finally {
			System.out.println("always execute irrespective of execution");
		}

	}

}
