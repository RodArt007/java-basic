package com.rodtry.java_basic.variables;

public class A_DeclarationOfVariables {
	
	// Constante
	static final double pi = 3.1416;
	
	public static void main(String[] args){
		System.out.println("New class of variables.");
		int age = 43;
		float average = 78.6f;
		long longVar = 89000000000L;
		String nombre = "Rod Diaz";
		char genere = 'M'; 
		
		System.out.println(pi);
		
		// Since java 9, we can use var
		var example = 3.98765432189765432145623098765442123546789876543212345678900987664321f;
		System.out.println(example);
		
		// Operators
		int x = 2;
		System.out.println(x+=3); 
	}

}
