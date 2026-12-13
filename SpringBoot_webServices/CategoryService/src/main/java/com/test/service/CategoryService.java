package com.test.service;

import com.test.dto.CategoryDto;
import com.test.model.Category;

public interface CategoryService {

	Category getById(int cid);

	CategoryDto getProdCatById(int cid);

}
