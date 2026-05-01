package com.files;

import java.io.File;

public class Demo33 {

	public static void main(String[] args) {

		File f = new File("D:\\CORE JAVA\\MultiThredingAndCollections\\MultiThreading2");
		String[] list = f.list();

		for (String s : list) {

			System.out.println(s);

			File f1 = new File(f, s);

			if (f1.isFile()) {
				System.out.println("File " + s);
			}

			if(f1.isDirectory()) {
				System.out.println(s);

			}
		}

	}

}
