package com.cdac.spring.model;



import org.springframework.stereotype.Component;

@Component
public class Item {
	
	//@NotNull(message = "ID Should not be null")
	private int id;
	//@Size(min = 3,message = "Minimum, 3 Chars needed")
	private String category;
	//@Size(min = 4,message = "Minimum, 4 Chars needed")
	private String name;
	//@Min(value = 100,message="Rate not < 100.")
	//@Max(value = 100000,message = "Rate not > 100000.")
	private int rate;
	//@Min(value = 1,message="Qty not < 1. ")
	//@Max(value = 100,message = "Qty not > 100.")
	private int qty;
	
	public int getRate() {
		return rate;
	}
	public void setRate(int rate) {
		this.rate = rate;
	}
	@Override
	public String toString() {
		return "Item [id=" + id + ", category=" + category + ", name=" + name + ", rate=" + rate + ", qty=" + qty
				+ "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	
	

	
	

	
	

}
