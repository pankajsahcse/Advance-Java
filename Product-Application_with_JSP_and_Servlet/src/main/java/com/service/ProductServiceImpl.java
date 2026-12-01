package com.service;

import java.util.List;

import com.dao.ProductDao;
import com.dao.ProductDaoImpl;
import com.model.Product;

public class ProductServiceImpl implements ProductService{
	
	private ProductDao pdao;
	

	public ProductServiceImpl() {
		
		this.pdao = new ProductDaoImpl();
	}


	@Override
	public List<Product> getAllProduct() {
		
		return pdao.fetchAllProduct();
	}


	@Override
	public Product getProductById(int pid) {
		
		return pdao.getProductById(pid);
	}


	@Override
	public Boolean updateProdcut(Product p) {
		
		return pdao.updateProduct(p);
	}


	@Override
	public Boolean addProduct(Product p) {
		
		return pdao.addProduct(p);
		
	}


	@Override
	public boolean removeProduct(int pid) {
		
		return pdao.deleteProductById(pid);
	}


	
}
