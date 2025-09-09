package com.demo.product_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.product_service.entity.Product;
import com.demo.product_service.repository.ProductsRepository;

@RestController
@RequestMapping("/products")
public class ProductController {
   
	@Autowired
	ProductsRepository productsRepository;
	
	
	//Create a product 
	@PostMapping
	public Product addProduct(@RequestBody Product product) {
		return productsRepository.save(product);
	}
	//Get all products
	@GetMapping
	public List<Product> getAllProducts(){
		return productsRepository.findAll();
	}
	//Get a product by ID
	@GetMapping("/{productId}")
	public ResponseEntity<Product> getProductByID(@PathVariable Long productId){
		Product product = productsRepository.findById(productId)
				          .orElseThrow(()-> new RuntimeException("Product not found with ID "+ productId));
		return ResponseEntity.ok(product);
		
	}
	//delete product by ID
	@DeleteMapping("/{productId}")
	public String deleteProductById(@PathVariable Long productId){
		     productsRepository.deleteById(productId);
		return "Product with ID "+productId + " Successfully deleted" ;		         
		
	}
	
}
