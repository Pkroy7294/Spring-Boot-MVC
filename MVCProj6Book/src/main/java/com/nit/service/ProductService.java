package com.nit.service;

import java.util.List;

import com.nit.entity.Product;

public interface ProductService {

	public boolean saveProduct(Product p);

	public List<Product> getProducts();
}
