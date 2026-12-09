package com.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.ProductDao;
import com.model.Product;

@Service
public class ProductServiceImpl implements ProductService {

	Scanner sc = new Scanner(System.in);

	@Autowired
	private ProductDao dao;

	@Override
	public boolean addnewProduct() {

		System.out.println("Enter Product id");
		int pid = sc.nextInt();

		System.out.println("Enter Product Name");
		String pname = sc.next();

		System.out.println("Enter Product Quantity");
		int qty = sc.nextInt();

		System.out.println("Enter Product Price");
		Double price = sc.nextDouble();

		System.out.println("Enter Date format DD/MM/YYYY");
		String dt = sc.next();

		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		LocalDate date = LocalDate.parse(dt, dtf);

		Product p = new Product(pid, pname, qty, price, date);

		return dao.addProduct(p);
	}

	@Override
	public boolean deleteById(int pid) {
		// TODO Auto-generated method stub
		return dao.deleteById(pid);
	}

	@Override
	public boolean modifyById(int pid, int qty, double price) {

		return dao.updateById(pid, qty, price);
	}

	@Override
	public List<Product> getAllProducts() {
		
		return dao.getAllProducts();
	}

	@Override
	public Product getById(int pid) {
		
		return dao.getProductById(pid);
	}

	@Override
	public List<Product> getBySortedOnPrice() {
		
		return dao.getSortedProduct();
	}

}
