package com.dao;

import java.util.List;

import com.model.Product;

public interface ProductDao {

	List<Product> fetchAllProduct();

	Product getProductById(int pid);

	Boolean updateProduct(Product p);

	Boolean addProduct(Product p);

	boolean deleteProductById(int pid);

}
