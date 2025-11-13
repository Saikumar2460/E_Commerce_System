package com.entity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class ShoppingCart
{
	List<CartItem> items = new ArrayList<CartItem>();
	Scanner sc = new Scanner(System.in);
	public void addProduct(Product product, int quantity)
	{
		if(product == null)
		{
			System.out.println("Cannot add null product");
			return;	
		}
		
		if(quantity<=0)
		{
			System.out.println("Quantity must be greater than 0");
			return;
		}
		
		
		for(CartItem item : items)
		{
			if(item.getProduct().getProductId() == product.getProductId())
			{
				item.increaseQuantity(quantity);
				 System.out.println("Quantity updated for product: " + product.getName());
		            return;
			}
		}
		
		CartItem cartItem = new CartItem(product, quantity);
		items.add(cartItem);
		 System.out.println("Product added: " + product.getName());
	}
	public void removeProduct(int id)
	{
		Iterator<CartItem> iterator = items.iterator();
		while(iterator.hasNext())
		{
			CartItem item = iterator.next();
			if(item.getProduct().getProductId() == id)
			{
				iterator.remove();
				 System.out.println("Removed product: " + item.getProduct().getName());
		         return;
			}
		}
		System.out.println("Product with id " + id + " not found in cart.");
	}
	public void updateQuantity(int productId,int newQnty)
	{
		if(newQnty<=0)
		{
			System.out.println("Quantity must be greater than 0");
			return;
		}
		
		for(CartItem item : items)
		{
			if(item.getProduct().getProductId() == productId)
			{
				int oldQnty = item.getQuantity();
				item.setQuantity(newQnty);
				 System.out.println("Updated quantity for " + item.getProduct().getName() +
                         " from " + oldQnty + " to " + newQnty);
				 return;
			}
		}
		 System.out.println("Product with ID " + productId + " not found in cart.");
	}
	public void showDetails()
	{
		if (items.isEmpty()) {
	        System.out.println("Cart is empty.");
	        return;
	    }
		for(CartItem item : items)
		{
			item.getProduct().displayDetails();
			 System.out.println("Quantity : " + item.getQuantity());
			System.out.println("---------------------------------------");
		}
	}
}
