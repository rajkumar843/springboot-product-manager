package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Product;

public interface Iservice {

	Integer saveProduct(Product prod);

	void updateProduct(Product id);

	void deleteProduct(Integer id);

	Product getOneProduct(Integer id);

	List<Product> getAll();
	
	public void updateProductCodeById(String code, Integer id);
}
