package com.service;

import java.util.List;

import com.model.Product;

public interface ProductService {

	boolean addnewProduct();

	boolean deleteById(int pid);

	boolean modifyById(int pid, int qty, double price);

	List<Product> getAllProducts();

	Product getById(int pid);

	List<Product> getBySortedOnPrice();

}
