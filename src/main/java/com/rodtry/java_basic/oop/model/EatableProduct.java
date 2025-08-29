package com.rodtry.java_basic.oop.model;

public class EatableProduct extends Product {
	
	private double calories;

	public EatableProduct() {
		
	}
	
	public EatableProduct(
			int id,
			double price,
			String description,
			double calories) {
		super(id,price,description);
		this.calories = calories;
	}
	
	public double getCalories() {
		return calories;
	}

	public void setCalories(double calories) {
		this.calories = calories;
	}

}
