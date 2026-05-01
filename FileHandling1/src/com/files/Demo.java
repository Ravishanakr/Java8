package com.files;

import java.io.File;
import java.io.IOException;

public class Demo {

	public static void main(String[] args) throws IOException {

		File f1 = new File("abc.txt");
		boolean createNewFile = f1.createNewFile();
		System.out.println(createNewFile);

		File f2 = new File("Folder");
		boolean mkdir = f2.mkdir();
		System.out.println(mkdir);

		
		
		File f3=new File(f2, "xyz.txt");
		f3.createNewFile();
		
	}
}
