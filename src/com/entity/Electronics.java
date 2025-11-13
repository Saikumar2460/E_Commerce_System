package com.entity;

public class Electronics extends Product
{
	String brand;
	String warrantyMonths;
	@Override
	public void calculateDiscount() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void displayDetails() {
		// TODO Auto-generated method stub
		System.out.println("Id 		 : "+getProductId());
		System.out.println("Product  : "+getName());
		System.out.println("Brand    : "+brand);
		System.out.println("Warranty : "+warrantyMonths);
		System.out.println("Price    : "+getPrice());
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getWarrantyMonths() {
		return warrantyMonths;
	}
	public void setWarrantyMonths(String warrantyMonths) {
		this.warrantyMonths = warrantyMonths;
	}
	
	
}
