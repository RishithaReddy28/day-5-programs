package com.codegnan.fundamentals;

import java.util.Scanner;

public class SimpleComputInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Principle");
		double Principle=sc.nextDouble();
		System.out.println("Rate of interest %");
		double roi=sc.nextDouble();
		System.out.println("Time in months");
		double months=sc.nextDouble();
		double year=months/12.0;
		double si=(Principle*roi*year)/100;
		double ci=Principle*Math.pow((1+roi/100),year)-Principle;
		double stotal=si+Principle;
		double ctotal=Principle*Math.pow((1+roi/100),year);
		System.out.println("Simple Interest is : "+si);
		System.out.println("Compound Interest is: "+ci);
		System.out.println("Simple Interest total is : "+stotal);
		System.out.println("Compound Interest total is: "+ctotal);
		sc.close();

	}

}
