package com.boot.Rest.Exception;

public class ProductNotFoundException extends RuntimeException {

	public ProductNotFoundException(Long id) {
		super("product Not found with id:" + id);
	}
}
