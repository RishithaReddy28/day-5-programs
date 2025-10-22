package com.codegnan.fundamentals;

import java.util.Scanner;

public class CompoundTottalInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Principle");
		double Principle=sc.nextDouble();
		System.out.println("Rate of interest %");
		double roi=sc.nextDouble();
		System.out.println("Time in years");
		double year=sc.nextDouble();
		double Amount=Principle*Math.pow((1+roi/100),year);
		System.out.println("Amount is: "+Amount);
		double Compound=Amount-Principle;
		System.out.println("Compound Interest is: "+Compound);
		sc.close();

	}

}
