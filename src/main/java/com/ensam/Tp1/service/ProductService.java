package com.ensam.Tp1.service;

import com.ensam.Tp1.model.Product;
import com.ensam.Tp1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public List<Product> getAllProduct(){
        return repo.findAll();
    }
    public Product getProduct (long id){
        return repo.findById(id).orElse(new Product());
    }
    public Product addProduct(Product p){
        return repo.save(p);
    }
    public void deleteProduct(long id){
        repo.deleteById(id);
    }
    public Product updateProduct(long id, Product product) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        return repo.save(existing);
    }

}
