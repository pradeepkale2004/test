package com.Interface;

public class triangle implements shapes {
	double base;
	double height;
	
	public triangle(double b, double h ) {
		this.base=b;
		this.height=h;	
	}

	@Override
	public void area() {
		double areatri=0.5*base*height;
		System.out.println("Area of Triangle is "+areatri);
		
	}

	@Override
	public void perimeter() {
		// TODO Auto-generated method stub
		
	}

}
