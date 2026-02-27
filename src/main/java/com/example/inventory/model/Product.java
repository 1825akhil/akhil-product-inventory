package com.example.inventory.model;

import jakarta.persistence.*;

@Entity
@Table(name="products")
public class Product {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String name;
	private int quantity;
	private long buyprice;
	private long currentprice;
	
	
//	public Product(long id, String name, int quantity, long buyprice, long currentprice) {
//		this.id = id;
//		this.name = name;
//		this.quantity = quantity;
//		this.buyprice = buyprice;
//		this.currentprice = currentprice;
//	}
	
	public Product() {
		
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getQuantity() {
		return quantity;
	}


	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}


	public long getBuyprice() {
		return buyprice;
	}


	public void setBuyprice(long buyprice) {
		this.buyprice = buyprice;
	}


	public long getCurrentprice() {
		return currentprice;
	}


	public void setCurrentprice(long currentprice) {
		this.currentprice = currentprice;
	}
	
	
	
	
	
}
