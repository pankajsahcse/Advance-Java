package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.dto.ProductDto;
import com.test.model.Product;
import com.test.service.ProductService;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	private ProductService pservice;

	@GetMapping("getproducts")
	public ResponseEntity<List<Product>> getAllProducts() {
		List<Product> plist = pservice.getAllProducts();

		return ResponseEntity.ok(plist);
	}

	@GetMapping("/getproduct/{pid}")
	public ResponseEntity<Product> getProductById(@PathVariable int pid) {

		Product p = pservice.getProductById(pid);

		if (p != null) {
			return ResponseEntity.ok(p);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

//	@PostMapping("/addproduct")
//	public ResponseEntity<Product> addProduct(@RequestBody Product p) {
//		Product saveProduct = pservice.addProduct(p);
//
//		return ResponseEntity.status(HttpStatus.CREATED).body(saveProduct);
//	}

	@PostMapping("/addproduct")
	public ResponseEntity<String> addProduct(@RequestBody Product p) {

		pservice.addProduct(p);

		return ResponseEntity.ok("Product added successfully");
	}

	@PutMapping("/updateproducts/{pid}")
	public ResponseEntity<String> updateProduct(@RequestBody Product p) {
		boolean status = pservice.updateProduct(p);
		if (status) {
			return ResponseEntity.ok("data update successfully");
		} else {
			return ResponseEntity.ok("Error occured");
		}
	}

	@DeleteMapping("/delete/{pid}")
	public ResponseEntity<Void> deleteProductById(@PathVariable int pid) {
		pservice.deleteProductbyId(pid);

		return ResponseEntity.noContent().build();
	}

}
