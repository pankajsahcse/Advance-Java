package com.test.service;

import java.util.List;

import com.test.dto.ProductDto;
import com.test.model.Product;

public interface ProductService {

	List<Product> getAllProducts();

	void deleteProductbyId(int pid);

	Product addProduct(Product p);

	boolean updateProduct(Product p);

	Product getProductById(int pid);

	List<ProductDto> getAllProducts(int cid);

}
