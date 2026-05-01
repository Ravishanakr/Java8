package com.files;

import java.io.FileWriter;
import java.io.IOException;

public class Demo3 {

	public static void main(String[] args) throws IOException {

		FileWriter f = new FileWriter("abc.txt");
		f.write("Hello  ");
		
		f.write("\n");

		f.write("all");
	
		
		f.close();

	}
}
