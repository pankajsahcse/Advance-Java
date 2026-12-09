package com.dao;

import java.util.List;

import com.model.Product;

public interface ProductDao {

	boolean addProduct(Product p);

	boolean deleteById(int pid);

	boolean updateById(int pid, int qty, double price);

	List<Product> getAllProducts();

	Product getProductById(int pid);

	List<Product> getSortedProduct();



}
