package com.example.inventory.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepo;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;
    
    public Product addProduct(Product p){
        return repo.save(p);
    }

   public List<Product> getAllProducts(){
        return repo.findAll();
    }

		    public Product getProductById(Long id){
		        Optional<Product> p = repo.findById(id);
		        return p.orElse(null);
		    }
    public String deleteProduct(Long id){
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}