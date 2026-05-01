package com.files;

import java.io.FileReader;
import java.io.IOException;

public class Demo4 {

	public static void main(String[] args) throws IOException {

		FileReader r = new FileReader("xyz.txt");

		int read = r.read();

		while (read != -1) {
			char c = (char) read;
			System.out.print(c);
			read = r.read();
		}

		r.close();

	}

}
