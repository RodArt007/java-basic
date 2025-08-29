package com.rodtry.exercises.week1.conditionals;

import java.util.Scanner;

public class A_Older_18 {
	public static void main(String args[]) {
		System.out.println("What is your age?");
		Scanner keyboard = new Scanner(System.in);
		int age = keyboard.nextInt();
		
		if(age <= 18){
			System.out.println("You are under the age of 18...");
		} else {
			System.out.println("You are over the age of 18!");
		} 
		keyboard.close();	
	}
}
