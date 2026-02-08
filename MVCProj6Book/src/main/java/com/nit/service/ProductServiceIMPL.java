package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.nit.entity.Product;
import com.nit.repository.ProductRepo;

public class ProductServiceIMPL implements ProductService{
	@Autowired
	private final ProductRepo repo;
	public ProductServiceIMPL(ProductRepo repo) {
		this.repo = repo;
	}

	@Override
	public boolean saveProduct(Product p) {
	
		Product saved = repo.save(p);
		return saved.getPid();
	}

	@Override
	public List<Product> getProducts() {
	
		return repo.findAll();
	}

}
