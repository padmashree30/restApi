package com.boot.Rest.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boot.Rest.Entity.Product;
import com.boot.Rest.Exception.ProductNotFoundException;
import com.boot.Rest.Repo.ProductRepository;

@Service
public class ProductService {

	 @Autowired
	private ProductRepository productRepo;

   
   
	
	//save Product
	public Product saveProduct(Product product) {
		return productRepo.save(product);
	}
	
	//Get All Products
	public List<Product> getAllProducts(){
		return productRepo.findAll();
	}
	
	
	//Get one Product by Id
	public Product getOneProduct(Long id){
		return productRepo.findById(id)
				.orElseThrow(()->new ProductNotFoundException(id));
	}
	
	//Update a product
	public Product updateProduct(Long id, Product updatedProduct) {
		Product p = productRepo.findById(id).orElseThrow(()->new ProductNotFoundException(id));
		
			p.setName(updatedProduct.getName());
			p.setPrice(updatedProduct.getPrice());
			p.setQuantity(updatedProduct.getQuantity());
			return productRepo.save(p);
		
	}
	
	//Delete Product by ID
	public void deleteProduct(Long id) {
		if(!productRepo.existsById(id)) {
			throw new ProductNotFoundException(id);
		}
		productRepo.deleteById(id);
	}
}
