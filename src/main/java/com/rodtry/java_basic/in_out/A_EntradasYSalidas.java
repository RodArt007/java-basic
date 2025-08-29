package com.rodtry.java_basic.in_out;

import java.util.Scanner;

public class A_EntradasYSalidas {
	public static void main(String[] args){
		System.out.println("Ingresa tu edad:");
		
		Scanner teclado = new Scanner(System.in);
		int edad = teclado.nextInt();
		
		if(edad >= 18){
			System.out.println("Mayor de edad...");
		} else {
			System.out.println("Menor de edad!");
		} 
		teclado.close();
	}
}
