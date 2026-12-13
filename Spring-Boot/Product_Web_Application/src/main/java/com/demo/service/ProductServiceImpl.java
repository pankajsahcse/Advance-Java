package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.ProductDao;
import com.demo.model.Product;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductDao pdao;

	@Override
	public List<Product> getAllProducts() {

		return pdao.findAll();
	}

	@Override
	public void addNewProduct(Product p) {
		pdao.save(p);

	}

	@Override
	public void deleteProductById(int pid) {

		pdao.deleteById(pid);

	}
	
	@Override
	public void updateProduct(Product prod) {
		Optional<Product> op=pdao.findById(prod.getPid());
		if(op.isPresent()) {
			Product p=op.get();
			p.setPname(prod.getPname());
			p.setQty(prod.getQty());
			p.setPrice(prod.getPrice());
			p.setMfgdate(prod.getMfgdate());
			//update the product
			pdao.save(p);
			
		}
		
	}

	@Override
	public Product getProductById(int pid) {
		Optional<Product> p = pdao.findById(pid);
		if (p.isPresent()) {
			return p.get();
		}
		return null;
	}

}
