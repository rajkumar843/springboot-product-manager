package com.example.demo.customException;

public class ProductNotFoundException extends RuntimeException {
	
	public ProductNotFoundException(){
		super();
	}
	
	public ProductNotFoundException(String msg){
		super(msg);
	}

}
