package com.entity;

public class Clothing extends Product
{
	String size;
	String materail;
	String colour;
	@Override
	public void calculateDiscount() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void displayDetails() {
		// TODO Auto-generated method stub
		System.out.println("Id       : "+getProductId());
		System.out.println("Product  : "+getName());
		System.out.println("Size     : "+size);
		System.out.println("Materail : "+materail);
		System.out.println("Colour   : "+colour);
		System.out.println("Price    : "+getPrice());
		
	}
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	public String getMaterail() {
		return materail;
	}
	public void setMaterail(String materail) {
		this.materail = materail;
	}
	public String getColour() {
		return colour;
	}
	public void setColour(String colour) {
		this.colour = colour;
	}
	
}
