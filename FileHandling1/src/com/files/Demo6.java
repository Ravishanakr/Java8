package com.files;

import java.io.PrintWriter;

public class Demo6 {

	public static void main(String[] args) {

		PrintWriter p = new PrintWriter(System.out);

		p.print("Heloo");
		p.flush();

		p.close();
	}

}
