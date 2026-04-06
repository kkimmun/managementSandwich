package com.kh.sandwich.model.vo;

public class Sandwich {
	
	private String name;
	private String ingredients;
	private int price;
	private int calorie;
	
	
	public Sandwich(String name, String ingredients, int price, int calorie) {
		super();
		this.name = name;
		this.ingredients = ingredients;
		this.price = price;
		this.calorie = calorie;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getIngredients() {
		return ingredients;
	}


	public void setIngredients(String ingredients) {
		this.ingredients = ingredients;
	}


	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		this.price = price;
	}


	public int getCalorie() {
		return calorie;
	}


	public void setCalorie(int calorie) {
		this.calorie = calorie;
	}


	@Override
	public boolean equals(Object obj) {
		return super.equals(obj);
	}
	
	
	
	
}
