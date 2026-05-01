package com.files;

import java.io.File;

public class Demo2 {

	public static void main(String[] args) {

		File f = new File("D:\\CORE JAVA");

		String[] list = f.list();

		for (String s : list) {

			System.out.println(s);
		}
	}
}
