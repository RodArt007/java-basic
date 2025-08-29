package com.rodtry.exercises.week1.variables;

public class D_Circle {
	
	public static void main(String args[]) {
		
		int ratio = 45;
		float area = circleArea(ratio);
		
		System.out.println("The area is: "+area);
	}
	
	static float circleArea(int ratio) {
		final float PI = 3.14159f;
		int diameter = ratio*ratio;
		
		return (PI*diameter);
	}

}
