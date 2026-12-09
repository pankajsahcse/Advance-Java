package com.test;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Controller;

import com.model.Product;
import com.service.ProductService;

@Controller
public class ProdcutTest {

	public static void main(String[] args) {

		ApplicationContext ctx = new ClassPathXmlApplicationContext("springConfig.xml");
		ProductService pservice = (ProductService) ctx.getBean("productServiceImpl");
		Scanner sc = new Scanner(System.in);
		int choice;
		do {

			System.out.println("""
						1. Add Product
						2. Delete product by id
			 		    3. Modify product
						4. Display All product
						5. Display Product By id
						6. Display product in sorted order of price
					 	0. Exit
					""");
			choice = sc.nextInt();
			switch (choice) {
			case 1 -> {
				boolean status = pservice.addnewProduct();
				if (status) {
					System.out.println("Product added successfully");
				} else {
					System.out.println("Error occured");
				}
			}
			case 2 -> {
				System.out.println("enetr pid to delete");
				int pid = sc.nextInt();
				boolean status = pservice.deleteById(pid);
				if (status) {
					System.out.println("Product deleted successfully");
				} else {
					System.out.println("Not Found " + pid);
				}
			}
			case 3 -> {
				System.out.println("enetr pid to modify");
				int pid = sc.nextInt();
				System.out.println("enetr Quantity to modify");
				int qty = sc.nextInt();
				System.out.println("enetr Price to modify");
				double price = sc.nextDouble();
				boolean status = pservice.modifyById(pid, qty, price);
				if (status) {
					System.out.println("Product updated  successfully");
				} else {
					System.out.println("Not Found " + pid);
				}
			}
			case 4 -> {
				List<Product> plist = pservice.getAllProducts();
				plist.forEach(System.out::println);

			}
			case 5 -> {
				System.out.println("Enter pid to display Product");
				int pid = sc.nextInt();
				Product p = pservice.getById(pid);
				if (p != null) {
					System.out.println(p);
				} else {
					System.out.println("Not found " + pid);
				}
			}
			case 6 -> {
				List<Product> plist = pservice.getBySortedOnPrice();
				plist.forEach(System.out::println);
			}
			case 0 -> {
				System.out.println("Thank you for visiting......");
				sc.close();
				((ClassPathXmlApplicationContext) ctx).close();
			}
			default -> {
				System.out.println("Wrong choice");
			}
			}

		} while (choice != 0);

	}

}
