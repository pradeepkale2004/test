package com.Interface;

public class circle implements shapes {
	double r=0.0;
	
	public circle(double r) {
		this.r=r;
	}

	@Override
	public void area() {
		//int r=10;
		double res= Math.PI*r*r; 
		System.out.println("Area of CIrcle is :"+res);
				// TODO Auto-generated method stub
		
	}

	@Override
	public void perimeter() {
		// TODO Auto-generated method stub
		double peri=2*Math.PI*r;
		
	}
	

}
