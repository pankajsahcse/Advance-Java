package com.test.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.test.dao.ProductDao;
import com.test.dto.ProductDto;
import com.test.mapper.ProductMapper;
import com.test.model.Product;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductDao pdao;

	@Override
	public List<Product> getAllProducts() {

		return pdao.findAll();
	}

	@Override
	public Product addProduct(Product p) {

		return pdao.save(p);
	}

	@Override
	public Product getProductById(int pid) {
		Optional<Product> p = pdao.findById(pid);

		if (p.isPresent()) {
			return p.get();
		}

		return null;
	}

	@Override
	public boolean updateProduct(Product p) {

		Optional<Product> op = pdao.findById(p.getPid());
		/*
		 * if(op.isPresent()) { Product prod = op.get(); prod.setPname(p.getPname());
		 * prod.setQty(p.getQty()); prod.setPrice(p.getPrice());
		 * prod.setMfgdate(p.getMfgdate()); prod.setCid(p.getCid());
		 * 
		 * pdao.save(prod); return true; } return false;
		 */

		if (op.isEmpty()) {
			return false;
		}

		Product prod = op.get();
		prod.setPname(p.getPname());
		prod.setQty(p.getQty());
		prod.setPrice(p.getPrice());
		prod.setMfgdate(p.getMfgdate());
		prod.setCid(p.getCid());

		pdao.save(prod);
		return true;
	}

	@Override
	public List<ProductDto> getAllProducts(int cid) {

		List<Product> plist = pdao.findAllByCid(cid);

		List<ProductDto> plist1 = plist.stream().map(prod -> ProductMapper.mapToProductDto(prod))
				.collect(Collectors.toList());

		return plist1;
	}

	@Override
	public void deleteProductbyId(int pid) {

		if (!pdao.existsById(pid)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
		}

		pdao.deleteById(pid);
	}

}
