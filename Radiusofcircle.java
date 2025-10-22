package com.codegnan.fundamentals;

import java.util.Scanner;

public class Radiusofcircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius");
		float r=sc.nextInt();
		float area=(float)3.14*r*r;
		//System.out.println(area);
		System.out.printf("area: %.2f%n",area);
		sc.close();
	}
}
