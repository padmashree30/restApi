package com.boot.Rest.Controller;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.boot.Rest.ApiResponse.ApiResponse;
import com.boot.Rest.Entity.Product;
import com.boot.Rest.Service.ProductService;

@RestController
@RequestMapping("/restApi/product")
public class ProductController {

	@Autowired
	private ProductService service;
	
    //Create New Product
    @PostMapping("/addProduct")
	public ResponseEntity<ApiResponse<Product>> saveProduct(@RequestBody Product p){
	Product newProduct=	service.saveProduct(p);
	ApiResponse<Product> response = 
			new ApiResponse<Product>(201,"New Product Created successfull! ", newProduct, LocalDateTime.now());
		return ResponseEntity.ok(response);
	}
	
	//Get All Product
	@GetMapping("/getAllProducts")
	public List<Product> getAllProduct(){
		return service.getAllProducts();
	}
	
	//Get a product by id
	@GetMapping("/getProduct/{id}")
	public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable Long id){
		Product foundProduct = service.getOneProduct(id);
		ApiResponse<Product> response = 
				new ApiResponse<Product>(200,"Product is Found: ", foundProduct, LocalDateTime.now());
		return ResponseEntity.ok(response);
	}
	
	//update Product
	@PutMapping("/updateProduct/{id}")
	public ResponseEntity<ApiResponse<Product>> updateProduct(@PathVariable Long id,@RequestBody Product p){
	Product updatedProduct=	service.updateProduct(id, p);
	ApiResponse<Product> response = 
			new ApiResponse<Product>(200,"Product Updated Succesfully",updatedProduct, LocalDateTime.now());
	    return ResponseEntity.ok(response);
	}
	
	//Delete Product
	@DeleteMapping("/deleteProduct/{id}")
	public ResponseEntity<ApiResponse<String>> DeleteProduct(@PathVariable Long id) {
		service.deleteProduct(id);
		
		ApiResponse<String> response = new ApiResponse<>(
                200,
                "Product Deleted Successfully",
                "Product with ID " + id + " deleted",
                LocalDateTime.now()
        );
		return ResponseEntity.ok(response);
	}
	
	
}
