package edu.jspiders.oops_class_and_object.entity;

public class Student {
	int id;
	String name;
	String mailId;
	long contactNumber;
	static String city;
	static String state;
	static String country;
	static {
		city = "Davanagere";
		state = "Karnataka";
		country = "India";
	}
	public Student(int id, String name, String mailId, long contactNumber) {
		this.id = id;
		this.name = name;
		this.mailId = mailId;
		this.contactNumber = contactNumber;
	}
}