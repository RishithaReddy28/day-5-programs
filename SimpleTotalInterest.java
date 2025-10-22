package com.codegnan.fundamentals;

import java.util.Scanner;

public class SimpleTotalInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Principle");
		double Principle=sc.nextDouble();
		System.out.println("Rate of interest %");
		double roi=sc.nextDouble();
		System.out.println("Time in years");
		double year=sc.nextDouble();
		double si=(Principle*roi*year)/100;
		System.out.println("Simple Interest: "+si);
		double Total=Principle+si;
		System.out.println("Total Amount is: "+Total);
		sc.close();
	}

}
