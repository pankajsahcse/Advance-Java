package com.test.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.dao.ProductDao;
import com.test.dto.ProductDto;
import com.test.mapper.ProductMapper;
import com.test.model.Product;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductDao pdao;

	@Override
	public List<ProductDto> getAllProducts(int cid) {

		List<Product> plist = pdao.findAllByCid(cid);

		List<ProductDto> plist1 = plist.stream().map(prod -> ProductMapper.mapToProductDto(prod))
				.collect(Collectors.toList());

		return plist1;
	}

}
