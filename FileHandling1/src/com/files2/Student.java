package com.files2;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Student implements Serializable {

	Integer id;
	String name;

	public Student(Integer id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) throws IOException {

		Student s = new Student(101, "Ravi");

		System.out.println("Serialization Strated");

		FileOutputStream f = new FileOutputStream("student.ser");

		ObjectOutputStream o = new ObjectOutputStream(f);

		o.writeObject(s);
		o.flush();
		o.close();

	}

}
