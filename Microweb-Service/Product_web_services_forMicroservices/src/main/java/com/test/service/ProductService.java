package com.test.service;

import java.util.List;

import com.test.dto.ProductDto;
import com.test.model.Product;

public interface ProductService {

	List<ProductDto> getAllProducts(int cid);

}
