package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Product;

public interface Myrepository extends JpaRepository<Product, Integer> {

	
	@Query("UPDATE Product SET prodCode=:code WHERE prodId=:id")
	public void updateProductCodeById(String code, Integer id);
	
	
}
