package com.Interface;
import java.util.Scanner;


public class interfacemain {
	public static void main (String args[]) {
		double r;
		System.out.println("Enter the Radius of Circle");
		Scanner sc=new Scanner(System.in);
		r=sc.nextDouble();
		circle c1= new circle(r);
		c1.area();
		
		triangle t1= new triangle(10 ,6);
		t1.area();
		sc.close();
	}

}
