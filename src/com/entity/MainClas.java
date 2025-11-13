package com.entity;

import java.util.Scanner;

public class MainClas
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		ShoppingCart cart = new ShoppingCart();
		System.out.println("-----------------Welcome To Ecommerce System-----------------");
		while(true)
		{
			System.out.println("1.Add Product\n2.Remove Product\n3.Update Product Quantity\n4.View All Products\n5.Exit");
			switch(sc.nextInt())
			{
			case 1:
			{
				System.out.println("1.Select Product Type : \n1.Electronics \n2.Clothing \n3.Books");
				switch(sc.nextInt())
				{
					case 1:
					{
						Product product = new Electronics();
						product.setProductId(IdGenerator.generateId());
						System.out.println("Enter Product Name");
						String name = sc.next();
						product.setName(name);
						sc.nextLine();
						Electronics  e = (Electronics) product;
						System.out.println("Enter Brand Name");
						e.setBrand(sc.next());
						System.out.println("Enter Warranty Months");
						e.setWarrantyMonths(sc.next());
						System.out.println("Enter Price");
						product.setPrice(sc.nextDouble());
						System.out.println("Enter How Many Quantity to Add");
						int qnty = sc.nextInt();
						cart.addProduct(product, qnty);
						
					}
					break;
				case 2:
					{
						Product product = new Clothing();
						product.setProductId(IdGenerator.generateId());
						System.out.println("Enter Product Name");
						String name = sc.next();
						product.setName(name);
						sc.nextLine();
						Clothing c = (Clothing) product;
						System.out.println("Enter Material");
						c.setMaterail(sc.next());
						System.out.println("Enter shirt Size");
						c.setSize(sc.next());
						System.out.println("Enter Colour");
						c.setColour(sc.next());
						System.out.println("Enter Price");
						product.setPrice(sc.nextDouble());
						System.out.println("Enter How Many Quantity to Add");
						int qnty = sc.nextInt();
						cart.addProduct(product, qnty);
						
					}
					break;
				case 3:
					{
						Product product = new Books();
						product.setProductId(IdGenerator.generateId());
						System.out.println("Enter Product Name");
						String name = sc.next();
						product.setName(name);
						sc.nextLine();
						Books b = (Books) product;
						System.out.println("Enter Author Name");
						b.setAuthor(sc.next());
						System.out.println("Enter Genre ");
						b.setGenre(sc.next());
						System.out.println("Enter Pages");
						b.setPages(sc.nextInt());
						System.out.println("Enter Price");
						product.setPrice(sc.nextDouble());
						System.out.println("Enter How Many Quantity to Add");
						int qnty = sc.nextInt();
						cart.addProduct(product, qnty);
					}
					break;
				default:System.out.println("Incorrect Option");
				}
			}
			break;
			case 2 :
				{
					System.out.println("Enter Product Id");
					int id = sc.nextInt();
					cart.removeProduct(id);
				}
				break;
			case 3 :
				{
					System.out.println("Enter Product Id");
					int id = sc.nextInt();
					System.out.println("How Much Quantity did you increase");
					int qnty = sc.nextInt();
					cart.updateQuantity(id, qnty);
				}
				break;
			case 4 :
				{
					cart.showDetails();
				}
				break;
			case 5 :
				System.out.println("Thank you");
				return;
			default:System.out.println("Invalid Option");
			}
		}
			
	}
}
