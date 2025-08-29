package com.rodtry.exercises.week1.conditionals;

public class B_BiggestNumber {
	
	public static void main(String args[]){
		int num1 = 43;
		int num2 = 43;
		
		if(num1 > num2) {
			System.out.println(num1 + " is larger than: " + num2);
		} else if(num1 < num2) {
			System.out.println(num1 + " is smaller than: " + num2);
		} else {
			System.out.println("they are equal!");
		}
	}

}
