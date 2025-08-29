package com.rodtry.java_basic.oop.model;

public class Product {
	private int id;
	private double price;
	private String description;
	
	public Product(){}
	
	public Product(int id, double price, String description) {
		this.id = id;
		this.price = price;
		this.description = description;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public int getId() {
		return this.id;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	

}
