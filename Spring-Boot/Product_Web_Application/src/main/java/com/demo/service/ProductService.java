package com.demo.service;

import java.util.List;


import com.demo.model.Product;


public interface ProductService {

	List<Product> getAllProducts();

	void addNewProduct(Product p);

	void deleteProductById(int pid);

	Product getProductById(int pid);

	void updateProduct(Product prod);

}
