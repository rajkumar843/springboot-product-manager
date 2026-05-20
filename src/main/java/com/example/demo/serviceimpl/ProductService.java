package com.example.demo.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.customException.ProductNotFoundException;
import com.example.demo.model.Product;
import com.example.demo.repo.Myrepository;
import com.example.demo.service.Iservice;

import jakarta.transaction.Transactional;

@Service
public class ProductService implements Iservice {

	@Autowired
	private Myrepository repo;

	@Override
	public Integer saveProduct(Product prod) {

		Double cost = prod.getProdCost();
		prod.setProdDis(cost * 12 / 100);
		prod.setProdGst(cost * 18 / 100);
		repo.save(prod);
		return prod.getProdId();
	}

	@Override
	public void updateProduct(Product id) {
		repo.save(id);
	}

	@Override
	public void deleteProduct(Integer id) {
		repo.delete(getOneProduct( id));
	}

	@Override
	public Product getOneProduct(Integer id) {
		Optional<Product> opt = repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		throw new ProductNotFoundException("product"+id+"not exist");
	}

	@Override
	public List<Product> getAll() {
		return repo.findAll();
	}

	@Transactional
	public void updateProductCodeById(String code, Integer id) {
		if(!repo.existsById(id)) {
			throw new ProductNotFoundException("product"+id+"not exist");
		}
		repo.updateProductCodeById(code, id);
	}
	
	

}
