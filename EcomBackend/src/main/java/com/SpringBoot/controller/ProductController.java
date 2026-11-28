package com.SpringBoot.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.SpringBoot.model.Product;
import com.SpringBoot.service.ProductService;
@RestController
@RequestMapping("/api")
@CrossOrigin//saying to accept any request from fronted
public class ProductController {
	
	@Autowired
	private ProductService productService;
	@GetMapping("/products")
	public ResponseEntity<List<Product>> getAllProducts() {
	    return new ResponseEntity<>(productService.getAllProducts(),HttpStatus.OK);
	}
	
	@GetMapping("/product/{id}")
	public ResponseEntity<Product> getProductById(@PathVariable int id) {
		Product product = productService.getProductById(id);
		if(product.getId() > 0)
		  return new ResponseEntity<>(product,HttpStatus.OK);
		else
		  return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PostMapping("/product")
	public ResponseEntity<?> addProduct(@RequestPart Product product,@RequestPart MultipartFile imageFile){
		Product savedProduct = null;
		try {
			savedProduct = productService.addOrUpdateProduct(product,imageFile);
			return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/product/{productId}/image")
	public ResponseEntity<byte[]> getImageById(@PathVariable int productId) {
		Product product = productService.getProductById(productId);
		if(product.getId() > 0)
			return new ResponseEntity<>(product.getImagedata(),HttpStatus.OK);
		else
			 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		
	}
	
	@PutMapping("/product/{id}")
	public ResponseEntity<String> addOrUpdateProduct(@PathVariable int id,@RequestPart Product product,@RequestPart MultipartFile imageFile){
		Product updatedProduct = null; 
		try {
		updatedProduct = productService.addOrUpdateProduct(product,imageFile);
		return new ResponseEntity<>("Updated",HttpStatus.ACCEPTED);
		}
		catch(IOException e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("/product/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable int id){
		Product deletedProduct = productService.getProductById(id);
		if(deletedProduct != null) {
			productService.deleteProduct(id);
			return new ResponseEntity<>("Deleted",HttpStatus.OK);
		}
		else {
		    return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		  }
	}
	
	@GetMapping("/products/search")
	public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
		List<Product> product = productService.searchProducts(keyword);
		System.out.println("Searching with"+keyword);
		return new ResponseEntity<>(product,HttpStatus.OK);
	}
	
}
