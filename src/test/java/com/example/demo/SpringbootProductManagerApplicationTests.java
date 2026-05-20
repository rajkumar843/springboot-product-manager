package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.lang.ModuleLayer.Controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.demo.model.Product;
import com.example.demo.service.Iservice;

import jakarta.inject.Inject;

//@SpringBootTest
@ExtendWith(MockitoExtension.class)
class ControllerTest {
     
	
	 @Mock
     private Iservice service;
	 
	 @InjectMocks
	 private com.example.demo.controller.Controller controller;
	 
	 private Product product;
	 
	 @BeforeEach
	 public void setup() {
		 product = new Product();
		 product.setProdId(1);
		 product.setProdCode("ABC123");
		
	 }
	 
	 @Test
	 public void save_Product_Success() {
	 when(service.saveProduct(any(Product.class))).thenReturn(1);
	  ResponseEntity<String> response  = controller.saveProduct(product);
	  assertEquals(HttpStatus.ACCEPTED, response.getStatusCode());
	  assertTrue(response.getBody().contains("product data save1"));
		 
	 }
}
