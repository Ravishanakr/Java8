package com.files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Demo5 {

	public static void main(String[] args) throws IOException {

		FileReader r = new FileReader("xyz.txt");

		BufferedReader b = new BufferedReader(r);

		String readLine = b.readLine();

		while (readLine != null) {
			System.out.println(readLine);
			readLine = b.readLine();

		}

	}
}
