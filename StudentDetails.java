package com.codegnan.fundamentals;

import java.util.Scanner;

public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student name: ");
		String Name=sc.next();
		System.out.println("Enter Roll number: ");
		int Roll=sc.nextInt();
		System.out.println("Enter Age: ");
		int age=sc.nextInt();
		System.out.println("Enter Grade: ");
		char grade = sc.next().charAt(0);
		System.out.println("Student Name:"+Name);
		System.out.println("Student Roll Number:"+Roll);
		System.out.println("Student Age:"+age);
		System.out.println("Student Grade:"+grade);
		sc.close();
	}

}
