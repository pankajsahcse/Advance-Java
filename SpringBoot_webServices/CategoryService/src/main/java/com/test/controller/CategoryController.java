package com.test.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.test.dto.CategoryDto;
import com.test.model.Category;
import com.test.service.CategoryService;

@RestController
public class CategoryController {
	@Autowired
	CategoryService cservice;

	@GetMapping("/category/{cid}")
	public ResponseEntity<Category> getById(@PathVariable int cid) {
		Category c = cservice.getById(cid);
		if (c != null) {
			return ResponseEntity.ok(c);
		}
		return ResponseEntity.notFound().build();
	}

	@GetMapping("/categoryproduct/{cid}")
	public ResponseEntity<CategoryDto> getProductByCid(@PathVariable int cid) {
		CategoryDto cdto = cservice.getProdCatById(cid);
		return ResponseEntity.ok(cdto);

	}
}
