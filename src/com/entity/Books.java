package com.entity;

public class Books extends Product
{
	String author;
	String genre;
	int pages;
	@Override
	public void calculateDiscount() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void displayDetails() {
		// TODO Auto-generated method stub
		System.out.println("Id      : "+getProductId());
		System.out.println("Product : "+getName());
		System.out.println("Author  : "+author);
		System.out.println("Genre   : "+genre);
		System.out.println("Pages   : "+pages);
		System.out.println("Price   : "+getPrice());
		
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public int getPages() {
		return pages;
	}
	public void setPages(int pages) {
		this.pages = pages;
	}
	
}
