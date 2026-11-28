package com.service;

import java.util.List;

import com.model.Product;

public interface ProductService {

	List<Product> getAllProduct();

	Product getProductById(int pid);

	Boolean updateProdcut(Product p);

	Boolean addProduct(Product p);

	boolean removeProduct(int pid);

}
