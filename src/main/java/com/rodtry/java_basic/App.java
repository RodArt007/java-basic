package com.rodtry.java_basic;

import com.rodtry.java_basic.oop.model.EatableProduct;
import com.rodtry.java_basic.oop.model.Product;

/**
 * Hello world!
 *
 */
public class App 
{
	/**
	static String name;
	static int age;
	static final String role = "staff";
	
	
    public static void main( String[] args )
    {
    	int month = 8;
        System.out.println( "Hello World!" + role + name + age + month);
    } **/
	
	public static void main(String[] args)
    {
        
		Product botellaAgua = new Product();
		botellaAgua.setId(1);
		botellaAgua.setPrice(27.5);
		botellaAgua.setDescription("Agua ciel 1lt");
		
		System.out.println(botellaAgua.getId());
		System.out.println(botellaAgua.getPrice());
		System.out.println(botellaAgua.getDescription());
    
		Product paleta = new Product(2, 5, "Paleta mango chilito");
		
		System.out.println(paleta.getId());
		System.out.println(paleta.getPrice());
		System.out.println(paleta.getDescription());
		
		EatableProduct lunch = new EatableProduct(3, 40.99, "Subway vegetariano",203.49);
		
		System.out.println(lunch.getId());
		System.out.println(lunch.getPrice());
		System.out.println(lunch.getDescription());
		System.out.println(lunch.getCalories());
    
    }
}
