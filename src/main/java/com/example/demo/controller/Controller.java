package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.customException.ProductNotFoundException;
import com.example.demo.model.Product;
import com.example.demo.service.Iservice;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/product")
public class Controller {

	@Autowired
	private Iservice service;

	@PostMapping("/save")
	public ResponseEntity<String> saveProduct(@RequestBody Product p) {
		Integer id = service.saveProduct(p);
		String data = "product data save" + id;
		ResponseEntity<String> res = new ResponseEntity<String>(data, HttpStatus.ACCEPTED);
		return res;
	}

	@GetMapping("/all")
	public ResponseEntity<List<Product>> getAll() {
		List<Product> list = service.getAll();
		ResponseEntity<List<Product>> rs = new ResponseEntity<List<Product>>(list, HttpStatus.OK);
		return rs;
	}

	@GetMapping("/find/{id}")
	public ResponseEntity<?> getOneProduct(@PathVariable Integer id) {

		ResponseEntity<?> resEntity = null;

		try {
			Product pr = service.getOneProduct(id);
			resEntity = new ResponseEntity<Product>(pr, HttpStatus.OK);
		} catch (ProductNotFoundException e) {
			e.printStackTrace();
			resEntity = new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return resEntity;
	}

	@DeleteMapping("/remove/{id}")
	public ResponseEntity<String> deleteOneByid(@PathVariable Integer id) {

		ResponseEntity<String> rs = null;
		try {
			service.deleteProduct(id);
			rs = new ResponseEntity<String>("product removed" + id, HttpStatus.OK);
		} catch (ProductNotFoundException e) {
			e.printStackTrace();
			rs = new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return rs;
	}

	@PutMapping("/modify")
	public ResponseEntity<String> updateProduct(@RequestBody Product pr) {

		ResponseEntity<String> update = null;
		try {
			service.updateProduct(pr);
			update = new ResponseEntity<String>("product" + pr.getProdId() + "updated", HttpStatus.OK);
		} catch (ProductNotFoundException p) {
			p.printStackTrace();
			update = new ResponseEntity<String>("product not updated", HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return update;
	}

	@PatchMapping("/update/{id}/{code}")
	public ResponseEntity<String> updateProductCodePartially(@PathVariable String code, @PathVariable Integer id) {
		ResponseEntity<String> res = null;
		try {
			service.updateProductCodeById(code, id);
			res = new ResponseEntity<String>("product" + id + "updated with" + code + HttpStatus.OK, null);
		} catch (ProductNotFoundException prr) {

			res = new ResponseEntity<String>(prr.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

		}
		return res;
	}
}
