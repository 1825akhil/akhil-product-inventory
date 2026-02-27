package com.example.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.inventory.model.Product;
import com.example.inventory.service.ProductService;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public Product add(@RequestBody Product p){
        return service.addProduct(p);
    }

	 @GetMapping
	 	public List<Product> all(){
		        return service.getAllProducts();
		    }

    	@GetMapping("/{id}")
    	public Product get(@PathVariable Long id){
    		return service.getProductById(id);
    	}
    	
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        return service.deleteProduct(id);
    }
    
    
}