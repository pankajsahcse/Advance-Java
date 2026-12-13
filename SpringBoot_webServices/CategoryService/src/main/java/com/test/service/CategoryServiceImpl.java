package com.test.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.test.dao.CategoryDao;
import com.test.dto.CategoryDto;
import com.test.dto.ProductDto;
import com.test.model.Category;

@Service
public class CategoryServiceImpl implements CategoryService {

	@Autowired
	private RestClient restClient;

	@Autowired
	private CategoryDao cdao;

	@Override
	public Category getById(int cid) {
		Optional<Category> ob = cdao.findById(cid);

		if (ob.isPresent()) {
			return ob.get();
		}

		return null;
	}

	@Override
	public CategoryDto getProdCatById(int cid) {

		Category c = cdao.findById(cid)
				.orElseThrow(() -> new RuntimeException("Category not found"));
		
		List<ProductDto> productList = restClient.get()
				.uri("http://localhost:9090/product/category/" + cid).retrieve()
				.body(new ParameterizedTypeReference<List<ProductDto>>() {
				});

		return new CategoryDto(c, productList);
	}
}