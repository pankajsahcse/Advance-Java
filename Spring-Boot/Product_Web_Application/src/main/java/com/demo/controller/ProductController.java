package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.demo.model.Product;
import com.demo.service.ProductService;

@Controller
@RequestMapping("/product")
public class ProductController {

	@Autowired
	private ProductService pservice;

	@GetMapping("/products")
	public ModelAndView getAllProducts() {
		List<Product> plist = pservice.getAllProducts();

		return new ModelAndView("displayproduct", "plist", plist);
	}
	
	@GetMapping("/addproduct")
	public String showAddproductForm(Model m) {
		m.addAttribute("product", new Product());
		
		return "addproduct";
	}
	
	@PostMapping("insertProduct")
	
	public ModelAndView insertProduct(@ModelAttribute Product p) {
		pservice.addNewProduct(p);
		return new ModelAndView("redirect:/product/products");
	}
	

	
}
